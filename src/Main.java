import model.Book;
import model.Member;
import repository.BookRepository;
import repository.MemberRepository;

public class Main {
            public static void main(String[] args) {
                BookRepository bookRepository = new BookRepository();
                MemberRepository memberRepository = new MemberRepository();
                Book book1 = new Book(1, "It", "Ali", 200.23, 50);
                Book book2 = new Book(2, "History", "Mohammad", 20.23, 2);
                Book book3 = new Book(3, "Social", "Ali", (double)100.0F, 0);
                Book book4 = new Book(4, "History", "Mohammad", 25.62, 500);
                Book book5 = new Book(5, "It", "Ali", (double)1000.0F, 1);
                Member member1 = new Member(1, "johnDoe", "09125393028");
                Member member2 = new Member(2, "janeDoe", "09125393027");
                Member member3 = new Member(3, "MikeTyson", "09125393026");
                System.out.println("==============================     INSERT BOOKS :     ==================================");
                bookRepository.create(book1);
                System.out.println("------------");
                bookRepository.create(book2);
                System.out.println("------------");
                bookRepository.create(book3);
                System.out.println("------------");
                bookRepository.create(book4);
                System.out.println("------------");
                bookRepository.create(book5);
                System.out.println("==============================");
                memberRepository.createNewMember(member1);
                System.out.println("------------");
                memberRepository.createNewMember(member2);
                System.out.println("------------");
                memberRepository.createNewMember(member3);
                System.out.println("==============================");
                System.out.println("==============================     update and find price :     ==================================");
                bookRepository.UpdateBooksPrice(1, (double)50000.0F);
                System.out.println("------------------------------>>>>>>");
                bookRepository.findBooKByID(1);
                System.out.println("==============================     Delete Book :     ==================================");
                bookRepository.DeleteABook(5);
                bookRepository.findBooKByID(5);
                System.out.println();
                System.out.println("==============================     Delete Member :     ==================================");
                memberRepository.deleteMemberByID(1);
                memberRepository.FindAMemberByID(1);
    }
}