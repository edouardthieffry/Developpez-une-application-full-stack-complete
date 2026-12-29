package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.UserResponse;
import com.openclassrooms.mddapi.dto.UserUpdateRequest;
import com.openclassrooms.mddapi.exceptions.EmailAlreadyUsedException;
import com.openclassrooms.mddapi.exceptions.ResourceNotFoundException;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Recherche un utilisateur par son identifiant.
     *
     * @param id identifiant de l'utilisateur
     * @return l'utilisateur trouvé
     * @throws ResourceNotFoundException si aucun utilisateur ne correspond à cet identifiant
     */
    public User getUserById(final Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable."));
    }

    /**
     * Enregistre un nouvel utilisateur.
     *
     * @param user utilisateur à créer
     * @return l'utilisateur enregistré
     */
    @Transactional
    public User createUser(User user){
        return userRepository.save(user);
    }

    /**
     * Recherche un utilisateur par son adresse e-mail.
     *
     * @param email adresse e-mail de l'utilisateur
     * @return l'utilisateur trouvé
     * @throws ResourceNotFoundException si aucun utilisateur ne correspond à cette adresse
     */
    public User getUserByEmail(String email){
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable."));
    }

    /**
     * Supprime un utilisateur à partir de son identifiant.
     *
     * @param id identifiant de l'utilisateur à supprimer
     * @throws ResourceNotFoundException si aucun utilisateur ne correspond à cet identifiant
     */
    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Utilisateur introuvable.");
        }
        userRepository.deleteById(id);
    }

    /**
     * Récupère les informations de l'utilisateur actuellement connecté.
     *
     * @return les informations de l'utilisateur connecté
     */
    public UserResponse getCurrentUser() {
        User user = getAuthenticatedUser();
        return mapToUserResponse(user);
    }

    /**
     * Met à jour les informations renseignées de l'utilisateur connecté.
     *
     * @param dto nouvelles informations de l'utilisateur
     * @return les informations mises à jour de l'utilisateur
     * @throws EmailAlreadyUsedException si l'adresse e-mail est déjà utilisée
     */
    @Transactional
    public UserResponse updateCurrentUser(UserUpdateRequest dto) {
        User user = getAuthenticatedUser();

        if (dto.getUsername() != null && !dto.getUsername().isBlank()) {
            user.setUsername(dto.getUsername());
        }

        if (dto.getEmail() != null && !dto.getEmail().isBlank() &&
                !dto.getEmail().equals(user.getEmail())) {

            if (userRepository.existsByEmail(dto.getEmail())) {
                throw new EmailAlreadyUsedException("Cette adresse e-mail est déjà utilisée.");
            }
            user.setEmail(dto.getEmail());
        }

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        User updatedUser = userRepository.save(user);
        return mapToUserResponse(updatedUser);
    }

    /**
     * Récupère l'utilisateur associé à l'authentification courante.
     *
     * @return l'utilisateur authentifié
     * @throws ResourceNotFoundException si l'utilisateur authentifié n'existe pas
     */
    User getAuthenticatedUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur authentifié introuvable."));
    }

    /**
     * Convertit un utilisateur en objet de réponse.
     *
     * @param user utilisateur à convertir
     * @return les informations publiques de l'utilisateur
     */
    private UserResponse mapToUserResponse(User user) {
        UserResponse dto = new UserResponse();
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        return dto;
    }
}
