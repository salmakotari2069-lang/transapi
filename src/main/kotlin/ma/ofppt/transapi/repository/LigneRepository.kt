package ma.ofppt.transapi.repository

import ma.ofppt.transapi.entity.Ligne
import org.springframework.data.jpa.repository.JpaRepository

interface LigneRepository : JpaRepository<Ligne, Long>