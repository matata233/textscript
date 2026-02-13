package e2e;

import org.junit.Test;

public class UserStudyTest extends EndToEndTest{
    private static final String USER_STUDY_DIR = "user_study/";

    // Task #1 from checkin#3 user study
    // Insert some text at the beginning of the file, but only if the file begins with the word "Hello".
    // You can choose what text to insert.
    @Test
    public void test_insert_only_if_begins_with_hello_positive() throws Exception {
        runE2E(USER_STUDY_DIR, "insert_only_if_begins_with_hello_positive");
    }

    @Test
    public void test_insert_only_if_begins_with_hello_negative() throws Exception {
        runE2E(USER_STUDY_DIR, "insert_only_if_begins_with_hello_negative");
    }

    // Task #3 from checkin#3 user study
    // Replace only the first instance of "CAT" with "cat".
    @Test
    public void test_replace_only_the_first_instance_of_CAT_with_cat() throws Exception {
        runE2E(USER_STUDY_DIR, "replace_only_the_first_instance_of_CAT_with_cat");
    }

}
