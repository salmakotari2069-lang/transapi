package ma.ofppt.transapi.entity
import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
class Ligne(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var numero: String = "",
    var nom: String = "",
    var couleur: String? = null,

    @OneToMany(mappedBy = "ligne")
    @JsonIgnore
    var arrets: MutableList<Arret> = mutableListOf(),

    @OneToMany(mappedBy = "ligne")
    @JsonIgnore
    var bus: MutableList<Bus> = mutableListOf()
)