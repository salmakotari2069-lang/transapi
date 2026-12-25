package ma.ofppt.transapi.entity
import jakarta.persistence.*

@Entity
class Bus(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var matricule: String = "",
    var capacite: Int = 0,
    var statut: String = "EN_SERVICE",

    @ManyToOne
    @JoinColumn(name = "ligne_id")
    var ligne: Ligne? = null
)