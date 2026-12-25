package ma.ofppt.transapi.controller

import ma.ofppt.transapi.entity.Ligne
import ma.ofppt.transapi.service.LigneService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/lignes")
class LigneController(private val ligneService: LigneService) {

    @GetMapping
    fun lister(): List<Ligne> = ligneService.lister()

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Ligne> {
        val ligne = ligneService.chercherParId(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(ligne)
    }

    @PostMapping
    fun creer(@RequestBody ligne: Ligne): ResponseEntity<Ligne> =
        ResponseEntity.status(HttpStatus.CREATED).body(ligneService.creer(ligne))

    @PutMapping("/{id}")
    fun modifier(@PathVariable id: Long, @RequestBody ligne: Ligne): ResponseEntity<Ligne> {
        val modifiee = ligneService.modifier(id, ligne) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(modifiee)
    }

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {
        return if (ligneService.supprimer(id)) ResponseEntity.ok().build()
        else ResponseEntity.notFound().build()
    }
}