
package DSA.OOPs;
import java.util.ArrayList;

public class DesignBrowserHistory {
    ArrayList<String> history;
    int currentIndex;

    public DesignBrowserHistory(String homepage){
        history = new ArrayList<>();
        history.add(homepage);
        currentIndex = 0;
    }

    public void visit(String url){
        //Remove all forward history
        while (history.size() > currentIndex + 1) {
            history.remove(history.size() - 1);
        }

        //Add new website
        history.add(url);

        //update current position
        currentIndex++;
    }

    public String back(int steps){
        currentIndex = Math.max(0, currentIndex - steps);
        return history.get(currentIndex);
    }

    public String forward(int steps){
        currentIndex = Math.min(
                history.size() - 1,
                currentIndex + steps
        );
        return history.get(currentIndex);
    }

    public static void main(String[] args) {

        DesignBrowserHistory browser =
                new DesignBrowserHistory("google.com");

        browser.visit("youtube.com");
        browser.visit("facebook.com");
        browser.visit("instagram.com");

        System.out.println(browser.back(1));
        System.out.println(browser.back(1));
        System.out.println(browser.forward(1));

        browser.visit("linkedin.com");

        System.out.println(browser.forward(2));
        System.out.println(browser.back(2));
        System.out.println(browser.back(7));
    }
}
