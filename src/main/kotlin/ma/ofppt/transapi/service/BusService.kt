package ma.ofppt.transapi.service

import ma.ofppt.transapi.entity.Bus
import ma.ofppt.transapi.repository.BusRepository
import org.springframework.stereotype.Service

@Service
class BusService(private val busRepository: BusRepository) {

    fun lister(): List<Bus> = busRepository.findAll()

    fun chercherParId(id: Long): Bus? = busRepository.findById(id).orElse(null)

    fun creer(bus: Bus): Bus {
        bus.id = 0
        return busRepository.save(bus)
    }

    fun modifier(id: Long, nouveau: Bus): Bus? {
        val existant = chercherParId(id) ?: return null
        existant.matricule = nouveau.matricule
        existant.capacite = nouveau.capacite
        existant.statut = nouveau.statut
        existant.ligne = nouveau.ligne
        return busRepository.save(existant)
    }

    fun supprimer(id: Long): Boolean {
        if (!busRepository.existsById(id)) return false
        busRepository.deleteById(id)
        return true
    }
}