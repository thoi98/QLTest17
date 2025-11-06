package com.test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import com.google.common.collect.Lists;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.Geolocation;
import lombok.Builder;
import lombok.Getter;
import lombok.SneakyThrows;

public class EdelweissScraper {
    public static void main(String[] args) throws IOException {
        List<MFD> mfds = new Gson().fromJson(Files.readString(Path.of("/Users/laishramthoungamba/Desktop/edelweiss_mfd_data_cleaned.json")),
                                             new TypeToken<List<MFD>>() {}.getType());

        //        scrape();

        Map<String, List<MFD>> grouped = mfds.stream().collect(Collectors.toMap(x -> x.getMobile().trim(), Lists::newArrayList, (l1, l2) -> {
            l1.addAll(l2);
            return l1;
        }));
        mfds = grouped.entrySet().stream().map(x -> x.getValue().get(0)).toList();
        Files.writeString(Path.of("/Users/laishramthoungamba/Desktop/edelweiss_mfd_data_unique.json"), new Gson().toJson(mfds));

        int i = 0;

    }

    @SneakyThrows
    private static void scrape() {

        List<MFD> mfds = new Gson().fromJson(Files.readString(Path.of("/Users/laishramthoungamba/Desktop/edelweiss_mfd_data.json")),
                                             new TypeToken<List<MFD>>() {}.getType());
        Set<String> scraped = mfds.stream().map(MFD::getArea).collect(Collectors.toSet());
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context = browser.newContext(new Browser.NewContextOptions().setUserAgent(
                                                                                               "Mozilla/5.0 (Windows NT 10.0; Win64; x64) " +
                                                                                                       "AppleWebKit/537.36 (KHTML, like Gecko) " +
                                                                                                       "Chrome/120.0.0.0 Safari/537.36")
                                                                                       .setViewportSize(1920, 1080).setJavaScriptEnabled(true)
                                                                                       .setLocale("en-US").setTimezoneId("Asia/Kolkata")
                                                                                       .setPermissions(Arrays.asList("geolocation"))
                                                                                       .setGeolocation(new Geolocation(12.9716, 77.5946))
                                                        // Bangalore coordinates
                                                       );
            context.addInitScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined})");

            Page page = context.newPage();

            page.setExtraHTTPHeaders(Map.of("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8", "Accept-Language",
                                            "en-US,en;q=0.9", "Accept-Encoding", "gzip, deflate, br", "Connection", "keep-alive",
                                            "Upgrade-Insecure-Requests", "1"));

            List<String> areas = Lists.newArrayList("adoni", "adra", "Agartala", "Agra", "ahmedabad", "Ahmednagar", "Ajmer", "Akola", "Alappuzha",
                                                    "Aligarh", "Allahabad", "Alwar", "Ambala", "Ambikapur", "Amravati", "Amreli", "amritsar",
                                                    "Anakapalle", "Anand", "Anantapur", "Anjangaon", "Anjar", "Ankleshwar", "Arakkonam", "Araria",
                                                    "Arrah", "Arsikere", "Asansol", "Aska", "Aurangabad", "Azamgarh", "Bahadurgarh", "Bahraich",
                                                    "Balaghat", "Balangir", "Bally Jagachha", "Bankura", "Barabanki", "Barbil", "Bardhaman",
                                                    "Bareilly", "Barh", "Barmer", "Basti", "Batala", "Bathinda", "Begusarai", "Belagavi", "Bengaluru",
                                                    "Bettiah", "Bhadrak", "Bhagalpur", "Bharatpur", "Bharuch", "Bhavnagar", "Bhilwara", "Bhimavaram",
                                                    "Bhiwandi", "Bhiwani", "Bhongir", "bhopal", "bhubaneswar", "Bhuj", "Bikaner", "Bilaspur",
                                                    "Bokaro Steel City", "Buguda", "Burdwan - I", "Buxar", "Chaibasa", "Chandausi", "chandigarh",
                                                    "Chatra", "chennai", "Chhapra", "Chidambaram", "Chikkamagaluru", "Chittoor", "coimbatore",
                                                    "Cuttack", "Darbhanga", "Darjiling", "Davanagere", "dehradun", "delhi", "Deoghar", "Dhamtari",
                                                    "Dhanbad", "Dhenkanal", "Dhule", "Dibrugarh", "Dimapur", "Dinhata - I", "Direct", "Durg", "Erode",
                                                    "Etawah", "Faridabad", "Faridkot", "Fatehabad", "Firozabad", "Gadag", "GandhiNagar",
                                                    "Gangarampur", "Gangtok", "Gaya", "Giridih", "Godhra", "Gorakhpur", "Gudivada", "Gulbarga",
                                                    "Guntur", "gurgaon", "Guwahati", "Gwalior", "Hangal", "Hapur", "Hardwar", "Hindupur", "Hisar",
                                                    "Hoshiarpur", "Hubli", "hyderabad", "Ichalkaranji", "Imphal", "indore", "Itarsi", "Jabalpur",
                                                    "Jagraon", "Jagtial", "jaipur", "Jalandhar", "Jalpaiguri", "Jammu", "Jamnagar", "Jamshedpur",
                                                    "Jamui", "Jhansi", "Jharsuguda", "Jhumri Tilaiya", "Jodhpur", "Kadapa", "Kadi", "Kaithal",
                                                    "Kakinada", "Kalchini", "Kancheepuram", "Kannur", "kanpur", "Kapurthala", "Karimnagar", "Karur",
                                                    "Karvir", "Karwar", "Kendrapara", "Kendujhar", "Keshod", "Khair", "Khambhat", "Khammam", "Khanna",
                                                    "Kharagpur", "Kharar", "Kochi", "Kodungallur", "Kolar", "kolkata", "Kollam", "Korba", "Kottayam",
                                                    "Kozhikode", "Kudal", "Kurnool", "Lakhisarai", "Latur", "Lingasugur", "lucknow", "Ludhiana",
                                                    "Lunawada", "Madanapalle", "Madhubani", "Madurai", "Mahad", "Maharajganj", "Mahendragarh",
                                                    "Mahesana", "Malappuram", "Malegaon", "Malerkotla", "Malkapur", "Manavadar", "Mandi",
                                                    "Mandi Dabwali", "Mandla", "Mandsaur", "Mangaluru", "Mansa", "Mapusa", "Margao", "Mathura",
                                                    "Medinipur", "Meerut", "Memari", "Miryalaguda", "Modasa", "Moga", "Mohali", "Moradabad", "Morena",
                                                    "Muktsar", "mumbai", "Munger", "Muvattupuzha", "Muzaffarpur", "Mysore", "Nabha", "Nadiad",
                                                    "Nagapattinam", "Nagaur", "Nagda", "Nagercoil", "nagpur", "Naihati", "Nainital", "Najibabad",
                                                    "Nalbari", "Namakkal", "Nandgaon", "Nandura", "Nandyal", "Narnaul", "Narwana", "nashik",
                                                    "Naugarh", "Navsari", "Nawada", "Neemuch", "Nellore", "new delhi", "Nizamabad", "noida", "Obra",
                                                    "Ongole", "Osmanabad", "Padra", "Palacole", "Palakkad", "Palanpur", "Palghar", "Pali", "Palwal",
                                                    "Panaji", "Panchkula", "Pandharpur", "Panipat", "Panvel", "Parbhani", "Parli", "Patan",
                                                    "Pathanamthitta", "Patiala", "patna", "Pauri", "Paushi", "Perambalur", "Perumbavoor", "Phagwara",
                                                    "Pilani", "Pilibhit", "Pilkhuwa", "Pipariya", "Pondicherry", "Ponnur", "Porbandar", "Port Blair",
                                                    "Pratapgarh", "Pudukkottai", "pune", "Puri", "Purulia", "Puttur", "Rae Bareli", "Rahuri",
                                                    "Raigarh", "Raipur", "Rajahmundry", "Rajam", "Rajkot", "Rajnandgaon", "Rajsamand", "Rampur",
                                                    "Rampurhat", "Ranaghat", "ranchi", "Ranipet", "Ratlam", "Raurkela", "Rawatbhata", "Rewa",
                                                    "Rewari", "Rohtak", "Rupnagar", "Sagar", "Saharanpur", "Sainthia", "Salcete", "Salem",
                                                    "Samastipur", "Sambalpur", "Sangamner", "Sangli", "Sangrur", "Sankarankovil", "Satara",
                                                    "Savarkundla", "Sawai Madhopur", "Secunderabad", "Sendhwa", "Serampore", "Shahdol",
                                                    "Shahjahanpur", "Shamli", "Sheopur", "Shillong", "Shimla", "Shivamogga", "Shivpuri", "Shrigonda",
                                                    "Shrirampur", "Siddipet", "Sihor", "Sikar", "Silchar", "Siliguri", "Silvassa", "Sinnar", "Sirohi",
                                                    "Sirsa", "Sitapur", "Sivaganga", "Sivakasi", "Siwan", "Sojat", "Solapur", "Songadh", "Sonipat",
                                                    "Srikakulam", "Srinagar", "Sultanpur", "Sunabeda", "Sundargarh", "surat", "Suratgarh",
                                                    "Tadepalligudem", "Tenali", "thane", "Thanjavur", "Thiruvalla", "Thiruvallur",
                                                    "Thiruvananthapuram", "Thiruvarur", "Thrissur", "Tinsukia", "Tiruchirappalli", "Tirunelveli",
                                                    "Tirupati", "Tiruppur", "Tirur", "Tiruvallur", "Tiruvannamalai", "Tumkur", "Tumsar", "udaipur",
                                                    "Udhagamandalam", "Udhampur", "Udupi", "Ujjain", "Una", "Unjha", "Unnao", "Uran", "vadodara",
                                                    "Vaijapur", "Valsad", "Vaniyambadi", "Varanasi", "Vellore", "Vijayapura", "Vijayawada",
                                                    "Viluppuram", "Viramgam", "Virudhachalam", "Virudhunagar", "Visakhapatnam", "Visnagar", "Vita",
                                                    "Wadhwan", "Wankaner", "Warangal", "Wardha", "Warora", "Washim", "Yadgir", "Yamunanagar",
                                                    "Yavatmal", "Yawal", "Zirakpur");

            //            List<MFD> mfds = extractMFDData(page, "Barh");

            int a = 1;
            for (String area : areas) {
                System.out.print((a++) + ") " + area + " -> ");
                if (scraped.contains(area)) {
                    System.out.println("skip");
                    continue;
                }
                List<MFD> areaMFDs = extractMFDData(page, area);
                mfds.addAll(areaMFDs);
                System.out.println(areaMFDs.size());
            }
        } finally {
            Files.writeString(Path.of("/Users/laishramthoungamba/Desktop/edelweiss_mfd_data.json"), new Gson().toJson(mfds));
            int i = 0;
        }
    }

    private static List<MFD> extractMFDData(Page page, String area) {
        while (true) {
            try {
                page.navigate("https://www.edelweissmf.com/find-mf-distributor/" + area);
                page.waitForSelector(".subInnerDiv");
                List<MFD> mfds = new ArrayList<>();
                while (true) {
                    mfds.addAll(extractMFDDataFromPage(page.content()));
                    if (page.locator(".pagination-next").getAttribute("class").contains("disabled")) {
                        break;
                    }
                    page.locator(".pagination-next").click();
                }
                mfds.forEach(x -> x.area = area);
                return mfds;
            } catch (Exception ex) {
                if (page.locator("text='Data not found'").count() > 0) {
                    return new ArrayList<>();
                }
                ex.printStackTrace();
            }
        }
    }

    private static List<MFD> extractMFDDataFromPage(String html) {
        //page.locator(".pagination-next").getAttribute("class")
        Document document = Jsoup.parse(html);
        return document.getElementsByClass("subInnerDiv").stream().map(data -> {
            //noinspection CodeBlock2Expr
            int i = 0;
            return MFD.builder().name(data.child(0).child(0).ownText()).mobile(data.child(1).child(0).ownText()).email(data.child(1).child(1)
                                                                                                                           .ownText()).address(
                    data.child(1).child(2).ownText()).build();
        }).collect(Collectors.toList());
    }

    @Getter
    @Builder
    private static class MFD {
        private String name;

        private String mobile;

        private String email;

        private String address;

        private String area;
    }
}
