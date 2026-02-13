package e2e;

import org.junit.Test;

public class EdgeCaseTest extends EndToEndTest{
    private static final String EDGE_DIR = "edge_case/";

    @Test
    public void test_empty_program() throws Exception {
        runE2E(EDGE_DIR, "empty_program");
    }

    @Test
    public void test_newline_only_program() throws Exception {
        runE2E(EDGE_DIR, "newline_only_program");
    }

    @Test
    public void test_mix_nested_loop_if() throws Exception {
        runE2E(EDGE_DIR, "mix_nested_loop_if");
    }

}
