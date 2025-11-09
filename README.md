# Spring Cloud MSA 학습 프로젝트

Spring Cloud를 활용한 마이크로서비스 아키텍처(MSA) 학습을 위한 실습 프로젝트입니다.

## 기술 스택

- **Java 17**
- **Spring Boot 3.5.6**
- **Spring Cloud 2025.0.0**
  - Spring Cloud Netflix Eureka
  - Spring Cloud Gateway
  - Spring Cloud Config
- **Spring WebFlux**
- **Zipkin**
- **Gradle**

## 주요 기능

- **서비스 디스커버리:** Eureka를 통한 서비스 등록/검색 및 로드 밸런싱
- **중앙 설정 관리:** Spring Cloud Config로 설정 외부화 및 프로파일 관리
- **API Gateway:** 단일 진입점 구현, JWT 기반 인증/인가
- **서비스 간 통신:** OpenFeign을 활용한 선언적 REST 클라이언트 및 로드 밸런싱
- **분산 추적:** Zipkin으로 서비스 간 호출 추적 및 모니터링