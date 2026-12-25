package ma.ofppt.transapi.service

import ma.ofppt.transapi.entity.Ligne
import ma.ofppt.transapi.repository.LigneRepository
import org.springframework.stereotype.Service

@Service
class LigneService(private val ligneRepository: LigneRepository) {

    fun lister(): List<Ligne> = ligneRepository.findAll()

    fun chercherParId(id: Long): Ligne? = ligneRepository.findById(id).orElse(null)

    fun creer(ligne: Ligne): Ligne {
        ligne.id = 0
        return ligneRepository.save(ligne)
    }

    fun modifier(id: Long, nouvelle: Ligne): Ligne? {
        val existante = chercherParId(id) ?: return null
        existante.numero = nouvelle.numero
        existante.nom = nouvelle.nom
        existante.couleur = nouvelle.couleur
        return ligneRepository.save(existante)
    }

    fun supprimer(id: Long): Boolean {
        if (!ligneRepository.existsById(id)) return false
        ligneRepository.deleteById(id)
        return true
    }
}