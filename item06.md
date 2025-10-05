### Item 6 Avoid creating unnecessary objects
2ED에서는 Item 6

- 예제 문자열이 `String s = "stringette";` -> `String s= "bikini";`로 바뀜.
- Date, Calendar에 대한 예제 삭제
- 정규식 관련 최적화 예제 추가
	- String.matches 대신 Pattern.compile() 생성한 객체를 재사용해라.


