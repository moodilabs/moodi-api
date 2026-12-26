<div align="center">

# Moodi API

### 나의 무드에서 시작하는 여행

감정과 분위기에 맞는 여행지를 발견하고,<br />
AI가 나만의 여행 루트를 만들어주는 **Moodi**의 백엔드 API입니다.

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-4169E1?style=flat-square&logo=postgresql&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-DC382D?style=flat-square&logo=redis&logoColor=white)
![GCP](https://img.shields.io/badge/Google%20Cloud-4285F4?style=flat-square&logo=googlecloud&logoColor=white)
![GitHub Actions](https://img.shields.io/badge/GitHub%20Actions-2088FF?style=flat-square&logo=githubactions&logoColor=white)

[서비스 소개](#-서비스-소개) · [주요 기능](#-주요-기능) · [아키텍처](#-소프트웨어-아키텍처) · [기술 스택](#-기술-스택) · [인프라](#-시스템-아키텍처) · [CI/CD](#-cicd--테스트)

</div>

---

## 🌿 서비스 소개

**Moodi**는 장소나 지역뿐 아니라 사용자가 느끼고 싶은 감정과 분위기(무드)를 중심으로 여행지를 탐색하는 모바일 여행 서비스입니다.

사용자의 무드 선호도와 사진을 활용해 여행 스팟을 추천하고, 원하는 지역과 일정에 맞춰 AI 여행 루트를 생성합니다. 생성된 루트는 자유롭게 편집하고 저장하거나 다른 사용자에게 공유할 수 있습니다.

| Discover | Pick | Route |
| :---: | :---: | :---: |
| 취향에 맞는 여행지 탐색 | 사진 속 분위기를 AI로 분석 | 맞춤형 여행 일정 자동 생성 |
| 무드 기반 개인화 피드 | 사진 기반 무드 추천 | 1~5일 · 최대 5개 지역 |

### Project at a Glance

| Java 소스 파일 | 테스트 파일 | DB 마이그레이션 | 컨트롤러 | Bounded Context |
| :---: | :---: | :---: | :---: | :---: |
| **573** | **186** | **34** | **36** | **6 + Shared Kernel** |

> 프로젝트 정보 제공 시점 기준 집계입니다.

## ✨ 주요 기능

| 도메인 | 주요 기능 |
| --- | --- |
| **Member** · 회원 | Apple/Google 소셜 로그인, 온보딩, 프로필, 약관 동의, 무드 선호도 조사, 회원 탈퇴 |
| **Spot** · 여행지 | TourAPI 데이터 동기화, 여행지 콘텐츠 관리, LLM 기반 무드 태깅, 북마크 |
| **Discovery** · 추천 | 무드 개인화 Feed, 사진 AI 분석 기반 Pick, 추천 지역 |
| **Route** · 여행 루트 | AI 루트 생성, 편집 및 저장, Short Code 공유, 복제, 추천 루트 |
| **Support** · 고객지원 | 공지사항, FAQ, 약관, 1:1 문의 및 사진·동영상·PDF 첨부 |
| **Admin** · 관리자 | 관리자 인증, 대시보드, 회원·스팟·무드 태깅·콘텐츠·문의·추천 관리, 감사 로그 및 API 요청 로그 |

## 🧩 소프트웨어 아키텍처

Moodi API는 **Layered Architecture와 Bounded Context**를 기반으로 설계되었습니다. 모든 도메인에 동일한 수준의 DDD를 적용하지 않고, 여행 루트 도메인(Route)에 Full DDD를 적용하는 선택적 접근 방식을 사용합니다.

### Bounded Context

```mermaid
flowchart TB
    API[App API / Admin API]
    subgraph BC[Bounded Contexts]
        direction LR
        M[Member]
        S[Spot]
        D[Discovery]
        R[Route · Full DDD]
        U[Support]
        A[Admin]
    end
    API --> BC
    BC --- K[Shared Kernel]
```

### Layered Architecture

```mermaid
flowchart TD
    P[Presentation] --> A[Application]
    A --> D[Domain]
    I[Infrastructure] -->|포트 구현| A
    I -->|포트 구현 및 영속성 매핑| D
```

### 핵심 설계 원칙

| 설계 원칙 | 적용 방식 |
| --- | --- |
| **선택적 DDD** | Route에 Full DDD를 적용하고 나머지 컨텍스트에는 선택적으로 적용 |
| **순수 도메인 모델** | 도메인 객체를 POJO로 유지하고 JPA 매핑을 `orm.xml`로 분리 |
| **컨텍스트 간 결합도 최소화** | 다른 컨텍스트의 객체를 직접 참조하지 않고 ID로 참조 |
| **정합성 관리** | 컨텍스트 간 DB 외래 키 대신 애플리케이션에서 정합성 관리 |
| **아키텍처 규칙 자동 검증** | ArchUnit 테스트로 레이어 의존 규칙 강제 |

## 🛠 기술 스택

| Category | Stack |
| --- | --- |
| Language & Framework | Java 21, Spring Boot 4.1.0 |
| Persistence | Spring Data JPA, XML Mapping (`orm.xml`) |
| Database | PostgreSQL 17 (운영), H2 (테스트) |
| Migration | Flyway |
| Cache | Redis, Lettuce |
| Authentication | JWT (jjwt), Apple / Google Social Login |
| AI & External Data | LLM 기반 무드 태깅, AI 사진 분석 및 루트 생성, TourAPI |
| Storage | Google Cloud Storage, Signed URL |
| API Documentation | Spring REST Docs |
| Test | JUnit 5, AssertJ, Mockito, ArchUnit |
| Build | Gradle (Kotlin DSL) |
| Infrastructure | Google Cloud Run, Cloud SQL, Firebase Hosting, Artifact Registry, Vercel |
| CI/CD | GitHub Actions, Docker, Git Hook |

## ☁️ 시스템 아키텍처

Google Cloud Platform의 서울 리전(`asia-northeast3`)을 기반으로 백엔드 API를 운영합니다.

```mermaid
flowchart LR
    APP[Mobile App] --> HOST[Firebase Hosting<br/>moodi.kr]
    ADMIN[Admin Web<br/>Vercel] --> HOST
    subgraph GCP[Google Cloud Platform]
        HOST --> RUN[Cloud Run<br/>Moodi API]
        RUN --> DB[(Cloud SQL<br/>PostgreSQL 17)]
        RUN --> GCS[Cloud Storage]
        REG[Artifact Registry] --> RUN
    end
    RUN --> REDIS[(Redis)]
    RUN --> TOUR[TourAPI]
    RUN --> AI[AI Services]
    APP -. Signed URL 업로드 .-> GCS
```

### Infrastructure Components

| 구성 요소 | 역할 |
| --- | --- |
| Firebase Hosting | 도메인 프록시 및 SSL 자동 관리 |
| Cloud Run | Spring Boot API 컨테이너 실행 |
| Cloud SQL | PostgreSQL 17 운영 데이터베이스 |
| Cloud Storage | Pick 사진 및 고객 문의 첨부 파일 저장 |
| Artifact Registry | Docker 컨테이너 이미지 저장 |
| Vercel | 관리자 웹 프론트엔드 배포 |

## 🚀 CI/CD & 테스트

```mermaid
flowchart LR
    PR[Pull Request] --> TEST[Gradle Test]
    DEV[Push to develop] --> BUILD[Docker Build]
    BUILD --> REG[Artifact Registry]
    REG --> DEPLOY[Cloud Run Deploy]
```

| 단계 | 자동화 방식 |
| --- | --- |
| Local | Git Hook으로 push 전 테스트 실행 |
| CI | Pull Request 생성 시 GitHub Actions에서 `./gradlew test` 실행 |
| CD | `develop` 브랜치 push 시 Docker 이미지 빌드 및 Cloud Run 자동 배포 |

### 테스트 및 품질 관리

- **JUnit 5 · AssertJ · Mockito** — 테스트 작성 및 검증
- **ArchUnit** — 레이어 간 의존성 규칙 검증
- **H2** — 테스트 환경 데이터베이스
- **Spring REST Docs** — 테스트 기반 API 문서화
- **Flyway** — 데이터베이스 스키마 변경 이력 관리

### 테스트 실행

```bash
./gradlew test
```

---

<div align="center">

**Moodi — 나의 무드에서 시작하는 여행**

</div>
