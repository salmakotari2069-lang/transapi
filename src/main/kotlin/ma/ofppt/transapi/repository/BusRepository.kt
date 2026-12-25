package ma.ofppt.transapi.repository

import ma.ofppt.transapi.entity.Bus
import org.springframework.data.jpa.repository.JpaRepository

interface BusRepository : JpaRepository<Bus, Long>