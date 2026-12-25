package ma.ofppt.transapi.controller

import ma.ofppt.transapi.entity.Arret
import ma.ofppt.transapi.service.ArretService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/arrets")
class ArretController(private val arretService: ArretService) {

    @GetMapping
    fun lister(): List<Arret> = arretService.lister()

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Arret> {
        val arret = arretService.chercherParId(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(arret)
    }

    @PostMapping
    fun creer(@RequestBody arret: Arret): ResponseEntity<Arret> =
        ResponseEntity.status(HttpStatus.CREATED).body(arretService.creer(arret))

    @PutMapping("/{id}")
    fun modifier(@PathVariable id: Long, @RequestBody arret: Arret): ResponseEntity<Arret> {
        val modifie = arretService.modifier(id, arret) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(modifie)
    }

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {
        return if (arretService.supprimer(id)) ResponseEntity.ok().build()
        else ResponseEntity.notFound().build()
    }
}