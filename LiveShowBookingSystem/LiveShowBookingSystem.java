
import entity.Genre;
import entity.LiveShow;
import entity.ShowSlot;
import entity.TimeSlot;
import repository.BookingRepository;
import repository.ShowRepository;
import service.BookingService;
import service.SearchService;
import service.ShowService;
import service.TrendingService;

import java.util.*;

public class LiveShowBookingSystem {
    public static void main(String[] args) {
        ShowRepository showRepo = new ShowRepository();
        BookingRepository bookingRepo = new BookingRepository();

        ShowService showService = new ShowService(showRepo);
        BookingService bookingService = new BookingService(bookingRepo);
        SearchService searchService = new SearchService();

        showService.registerShow("TMKOC", Genre.COMEDY);

        showService.onboardSlots(
            "TMKOC",
            List.of(
                new ShowSlot(new TimeSlot(9,10), 3),
                new ShowSlot(new TimeSlot(12,13), 2)
            )
        );
        showService.registerShow("Manik Mahana Show", Genre.COMEDY);
        showService.onboardSlots(
                "Manik Mahana Show",
                List.of(
                        new ShowSlot(new TimeSlot(9,10), 3),
                        new ShowSlot(new TimeSlot(12,13), 2)
                )
        );
        showService.registerShow("The Sonu Nigam Live Event", Genre.SINGING);
        showService.onboardSlots(
                "The Sonu Nigam Live Event",
                List.of(
                        new ShowSlot(new TimeSlot(10,11), 3),
                        new ShowSlot(new TimeSlot(13,14), 2),
                        new ShowSlot(new TimeSlot(17,18), 1)
                )
        );

        searchService.searchByGenre(showRepo.findAll(), Genre.COMEDY);

        LiveShow tmkoc = showRepo.findByName("TMKOC");
        String id = bookingService.book("UserA", tmkoc, new TimeSlot(12,13), 2);
        searchService.searchByGenre(showRepo.findAll(), Genre.COMEDY);
        bookingService.viewBookingsByUser("UserA");
        bookingService.viewBookingsByShow("TMKOC");
        bookingService.cancel(id, tmkoc);
        searchService.searchByGenre(showRepo.findAll(), Genre.COMEDY);
        String id1 = bookingService.book("UserB", tmkoc, new TimeSlot(12,13), 2);
        String id3 = bookingService.book("UserC", tmkoc, new TimeSlot(12,13), 2);
        bookingService.cancel(id1, tmkoc);
        String id4 = bookingService.book("UserE", tmkoc, new TimeSlot(12,13), 2);
        String id2 = bookingService.book("UserD", showRepo.findByName("Manik Mahana Show"), new TimeSlot(12,13), 1);
        searchService.searchByGenre(showRepo.findAll(), Genre.COMEDY);
        showService.registerShow("The Arijit Singh Live Event", Genre.SINGING);
        showService.onboardSlots(
                "The Arijit Singh Live Event",
                List.of(
                        new ShowSlot(new TimeSlot(11,12), 3),
                        new ShowSlot(new TimeSlot(14,15), 2)
                )
        );
        searchService.searchByGenre(showRepo.findAll(), Genre.SINGING);
        System.out.println("Trending Show: " + TrendingService.trendingShow);
    }
}
