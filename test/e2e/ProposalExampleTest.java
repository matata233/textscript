package e2e;

import org.junit.Test;

public class ProposalExampleTest extends EndToEndTest {
    private static final String PROPOSAL_DIR = "proposal_example/";

    @Test
    public void test_ex1_insert_at_the_start() throws Exception {
        runE2E(PROPOSAL_DIR, "ex1_insert_at_the_start");
    }

    @Test
    public void test_ex2_insert_at_the_end() throws Exception {
        runE2E(PROPOSAL_DIR, "ex2_insert_at_the_end");
    }

    @Test
    public void test_ex3_find_the_first_cat() throws Exception {
        runE2E(PROPOSAL_DIR, "ex3_find_the_first_cat");
    }

    @Test
    public void test_ex4_replace_all_period_with_comma() throws Exception {
        runE2E(PROPOSAL_DIR, "ex4_replace_all_period_with_comma");
    }

    @Test
    public void test_ex5_replace_with_count() throws Exception {
        runE2E(PROPOSAL_DIR, "ex5_replace_with_count");
    }

    @Test
    public void test_ex6_remove_all_white_space() throws Exception {
        runE2E(PROPOSAL_DIR, "ex6_remove_all_white_space");
    }

    @Test
    public void test_ex7_complex_example() throws Exception {
        runE2E(PROPOSAL_DIR, "ex7_complex_example");
    }

}
