package ma.ofppt.transapi.repository

import ma.ofppt.transapi.entity.Arret
import org.springframework.data.jpa.repository.JpaRepository

interface ArretRepository : JpaRepository<Arret, Long>