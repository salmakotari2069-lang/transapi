package ma.ofppt.transapi.entity
import jakarta.persistence.*

@Entity
class Arret(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var nom: String = "",
    var quartier: String = "",

    @ManyToOne
    @JoinColumn(name = "ligne_id")
    var ligne: Ligne? = null
)