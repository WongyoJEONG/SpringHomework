프로젝트 수행 보고서

1. 개요

과제 제목: Spring Boot와 Thymeleaf를 활용한 사용자 관리 웹 애플리케이션 구현

수행 기간: 2025. 11. 27. ~ 2025. 11. 28. (총 2일간)

수행 인원: 정 원 교

2. 과제 목적 및 필요성

웹 프레임워크 학습: Java 기반의 최신 백엔드 프레임워크인 Spring Boot 3의 구조를 이해하고, MVC(Model-View-Controller) 패턴을 실제 프로젝트에 적용한다.

데이터 연동 실습: JPA(Java Persistence API)를 활용하여 Java 객체(Entity)와 관계형 데이터베이스(MySQL) 간의 매핑 및 데이터 처리(CRUD) 과정을 익힌다.

동적 웹 페이지 구현: 서버 템플릿 엔진인 Thymeleaf를 사용하여 서버 데이터를 HTML에 동적으로 렌더링하고, 로그인 상태에 따른 UI 제어(세션 관리)를 구현한다.

풀스택 기초 역량 강화: HTML5, CSS3(Bootstrap), JavaScript를 활용한 프론트엔드부터 DB 설계까지 웹 개발의 전 과정을 경험한다.

3. 사용 기술 및 개발 환경

Back-End

Framework: Spring Boot 3.5.8 (Java 21)

Build Tool: Gradle

Template Engine: Thymeleaf

ORM: Spring Data JPA

Database: MySQL 8.0

Front-End

Language: HTML5, CSS3, JavaScript (ES6+)

Library: Bootstrap 5.3 (UI 디자인), SweetAlert2 (알림창), Lombok (Java 코드 간소화)

Tools

IDE: IntelliJ IDEA

DB Client: MySQL Workbench (또는 DBeaver)

4. 주요 구현 기능

4.1. 회원가입 (Join)

UI/UX: Bootstrap을 활용한 반응형 카드 디자인 적용.

유효성 검사: JavaScript를 활용하여 아이디, 비밀번호(일치 여부 포함), 이름, 전화번호의 필수 입력 및 형식 검사 수행.

데이터 전송: HTML Form 태그를 활용한 POST 요청 및 Spring Controller의 @ModelAttribute를 통한 데이터 수신.

DB 저장: JPA Repository를 통해 회원 정보를 DB에 영구 저장.

4.2. 로그인 및 세션 관리 (Login & Session)

인증 로직: 사용자가 입력한 아이디/비밀번호와 DB 데이터를 대조하여 인증 수행.

세션 처리: HttpSession을 활용하여 로그인 성공 시 서버 세션에 사용자 정보(ID, 이름) 저장.

접근 제어: 로그인 여부(session.loginId 유무)에 따라 네비게이션 바(로그인/로그아웃) 및 메인 화면의 환영 문구를 동적으로 변경(Thymeleaf th:if/th:unless 활용).

4.3. 회원 목록 조회 (List)

데이터 조회: DB에 저장된 모든 회원 정보를 리스트 형태로 조회 (findAll).

데이터 가공: Entity를 직접 노출하지 않고 DTO(Data Transfer Object)로 변환하여 View 계층으로 전달.

권한 관리: 로그인하지 않은 사용자의 접근을 차단하고, 로그인한 사용자에게만 목록 데이터를 테이블 형태로 출력.

5. 어려웠던 점

Ambiguous Mapping 오류: MainController와 MemberController에서 동일한 URL(@GetMapping("/list"))을 매핑하여 발생한 서버 기동 오류를 확인하고, 역할에 따라 컨트롤러를 분리/정리하여 해결함.

데이터 바인딩 오류: HTML Form의 name 속성과 Java DTO의 필드명이 일치하지 않아 데이터가 null로 전송되는 문제를 발견하고, 변수명을 통일(userId, userPassword 등)하여 해결함. 그러나 HTML 폼 - DTO - ENITITY - DB로 이어질 때, 어디의 이름을 같게 해야 오류가 안 나는지 헷갈리고 있음. 

DB 타입 불일치: DB의 varchar 타입 컬럼과 Java Entity의 int 타입 변수 간 매핑 오류(Schema-validation)를 확인하고, 전화번호 필드를 String으로 수정하여 해결함.

서비스 클래스의 로직 짜는 것이 어려웠음.

어쩔 때 model, modelattribute, requestparam 어노테이션 아직도 헷갈림. 한번 더 해보고자함.

컨트롤러를 한번에 다 묶을지, 얼마만큼 쪼개야 하는 지 고민했었음. 비즈니스 로직은 따로 분리하는 것이 안전하다고 함.

로그아웃은 session.invalidate();가 중요함. 또 아이디 기억은 쿠키로 구현하고자 했는데 어려웠음.

CSS에 정말 소질이 없었다. 부트스트랩을 이용했지만, 차마 눈뜨고 못 봐줄 정도의 디자인 실력이어서 LLM의 도움이 정말 컸다. 시간이 있다면, CSS 더 공부하겠다는 생각이 들었다.

6. 결론 및 소감

이번 프로젝트를 통해 클라이언트(HTML)에서 전송한 데이터가 컨트롤러, 서비스를 거쳐 데이터베이스에 저장되는 웹 애플리케이션의 전체적인 데이터 흐름을 이해하는 계기가 되었다.

특히 HttpSession을 활용한 로그인 상태 유지와 Thymeleaf의 조건부 렌더링을 통해 "사용자 경험(UX)"을 고려한 기능을 구현해본 것이 가장 큰 수확이었다.

향후 비밀번호 암호화(Spring Security) 기능과 회원 정보 수정/삭제 기능을 추가하여 프로젝트를 고도화할 계획이다.할 계획이다.