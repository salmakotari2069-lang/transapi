package ma.ofppt.transapi.service

import ma.ofppt.transapi.entity.Arret
import ma.ofppt.transapi.repository.ArretRepository
import org.springframework.stereotype.Service

@Service
class ArretService(private val arretRepository: ArretRepository) {

    fun lister(): List<Arret> = arretRepository.findAll()

    fun chercherParId(id: Long): Arret? = arretRepository.findById(id).orElse(null)

    fun creer(arret: Arret): Arret {
        arret.id = 0
        return arretRepository.save(arret)
    }

    fun modifier(id: Long, nouveau: Arret): Arret? {
        val existant = chercherParId(id) ?: return null
        existant.nom = nouveau.nom
        existant.quartier = nouveau.quartier
        existant.ligne = nouveau.ligne
        return arretRepository.save(existant)
    }
    fun supprimer(id: Long): Boolean {
        if (!arretRepository.existsById(id)) return false
        arretRepository.deleteById(id)
        return true
    }
}