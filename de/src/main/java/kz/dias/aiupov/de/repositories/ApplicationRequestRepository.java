package kz.dias.aiupov.de.repositories;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import kz.dias.aiupov.de.entities.ApplicationRequest;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Repository
@Transactional
public interface ApplicationRequestRepository extends JpaRepository<ApplicationRequest, Long>{
    List<ApplicationRequest> findByHandled(boolean b);
}
