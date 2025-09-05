  class FileReaderApp {
      public static void main(String[] args) {

          if (args.length == 0) {
              System.out.println("파일명을 입력해주세요.");
              return;
          }

          String fileName = args[0];
          System.out.println("파일명: " + fileName + "을(를) 처리 중...");
          // 파일 읽기 로직 추가
      }
  }