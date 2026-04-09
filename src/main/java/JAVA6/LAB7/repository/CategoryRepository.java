package JAVA6.LAB7.repository;
import JAVA6.LAB7.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<Category, Long> {}
