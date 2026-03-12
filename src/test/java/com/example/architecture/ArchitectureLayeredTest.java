package com.example.architecture;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.DisplayName;
import org.springframework.web.bind.annotation.RestController;

@AnalyzeClasses(
        packages = "com.example.architecture",
        importOptions = ImportOption.DoNotIncludeTests.class
)
@DisplayName("아키텍처 패키지 구조 규칙")
class ArchitectureLayeredTest {

    @ArchTest
    @DisplayName("Controller는 presentation 패키지에 있어야 하고 @RestController여야 한다")
    void controllers_should_reside_in_presentation_and_be_rest_controllers(JavaClasses classes) {
        // API 진입점은 presentation 계층에만 두고, Spring MVC 컨트롤러임을 명확히 강제한다.
        ArchRule rule = classes()
                .that().haveSimpleNameEndingWith("Controller")
                .should().resideInAPackage("..presentation")
                .andShould().beAnnotatedWith(RestController.class);

        rule.check(classes);
    }

    @ArchTest
    @DisplayName("domain은 application, presentation, infrastructure에 의존하지 않아야 한다")
    void domain_should_not_depend_on_upper_layers(JavaClasses classes) {
        // domain 모델은 가장 안쪽 개념이므로 바깥 계층 구현을 알지 않도록 유지한다.
        ArchRule rule = noClasses()
                .that().resideInAPackage("..domain..")
                .should().dependOnClassesThat()
                .resideInAnyPackage(
                        "..application..",
                        "..presentation..",
                        "..infrastructure.."
                );

        rule.check(classes);
    }

    @ArchTest
    @DisplayName("presentation은 infrastructure 구현에 직접 의존하지 않아야 한다")
    void presentation_should_not_depend_on_infrastructure(JavaClasses classes) {
        // controller 와 HTTP DTO 는 인프라 구현 세부사항을 몰라야 계층 역할이 분명해진다.
        ArchRule rule = noClasses()
                .that().resideInAPackage("..presentation..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..infrastructure..");

        rule.check(classes);
    }

    @ArchTest
    @DisplayName("application은 presentation의 request/response/mapper에 의존하지 않아야 한다")
    void application_should_not_depend_on_presentation(JavaClasses classes) {
        // application 계층은 HTTP DTO 대신 command, query, domain 중심으로 동작해야 한다.
        ArchRule rule = noClasses()
                .that().resideInAPackage("..application..")
                .should().dependOnClassesThat()
                .resideInAnyPackage(
                        "..presentation.request..",
                        "..presentation.response..",
                        "..presentation.mapper.."
                );

        rule.check(classes);
    }

    @ArchTest
    @DisplayName("application.port 패키지의 타입은 인터페이스여야 한다")
    void ports_should_be_interfaces(JavaClasses classes) {
        // port 는 구현체가 아니라 경계 계약이므로 interface 로만 유지한다.
        ArchRule rule = classes()
                .that().resideInAPackage("..application.port..")
                .should().beInterfaces();

        rule.check(classes);
    }

    @ArchTest
    @DisplayName("현재 프로젝트가 layered architecture 규칙을 만족해야 한다")
    void pragmatic_layered_architecture_should_be_respected(JavaClasses classes) {
        // 기준:
        // 1. presentation 은 가장 바깥 진입점이다.
        // 2. application 은 presentation 에 의해 호출된다.
        // 3. infrastructure 는 application.port 구현이나 단순 persistence 지원을 위해
        //    application 계층을 참조할 수 있다.
        // 4. domain 은 application, infrastructure, presentation 에서 사용할 수 있다.
        //    (예: response DTO 에서 상태 enum 을 노출하는 경우)
        // 5. common 패키지는 공통 유틸/설정이므로 이 layered 규칙에서 제외한다.
        ArchRule rule = layeredArchitecture()
                .consideringOnlyDependenciesInLayers()
                .withOptionalLayers(true)
                .layer("Presentation").definedBy("..presentation..")
                .layer("Application").definedBy("..application..")
                .layer("Domain").definedBy("..domain..")
                .layer("Infrastructure").definedBy("..infrastructure..")

                // controller 와 request/response DTO 는 외부에서만 접근되는 진입점이다.
                .whereLayer("Presentation").mayNotBeAccessedByAnyLayer()

                // application 은 presentation 이 사용하고,
                // infrastructure 는 application.port 구현을 위해 접근할 수 있다.
                .whereLayer("Application").mayOnlyBeAccessedByLayers("Presentation", "Infrastructure")

                // domain 은 중심 모델이므로 여러 계층에서 참조할 수 있다.
                .whereLayer("Domain").mayOnlyBeAccessedByLayers(
                        "Presentation",
                        "Application",
                        "Infrastructure"
                )

                // infrastructure 는 persistence, cache, external client 구현을 담는다.
                // 현재 프로젝트는 application 이 단순 persistence 를 위해 infrastructure 를 직접 사용할 수 있게 둔다.
                .whereLayer("Infrastructure").mayOnlyBeAccessedByLayers("Application");

        rule.check(classes);
    }
}
