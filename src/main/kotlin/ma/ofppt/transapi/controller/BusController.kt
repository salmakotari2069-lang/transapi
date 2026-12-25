package ma.ofppt.transapi.controller

import ma.ofppt.transapi.entity.Bus
import ma.ofppt.transapi.service.BusService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/bus")
class BusController(private val busService: BusService) {

    @GetMapping
    fun lister(): List<Bus> = busService.lister()

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Bus> {
        val bus = busService.chercherParId(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(bus)
    }

    @PostMapping
    fun creer(@RequestBody bus: Bus): ResponseEntity<Bus> =
        ResponseEntity.status(HttpStatus.CREATED).body(busService.creer(bus))

    @PutMapping("/{id}")
    fun modifier(@PathVariable id: Long, @RequestBody bus: Bus): ResponseEntity<Bus> {
        val modifie = busService.modifier(id, bus) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(modifie)
    }

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {
        return if (busService.supprimer(id)) ResponseEntity.ok().build()
        else ResponseEntity.notFound().build()
    }
}