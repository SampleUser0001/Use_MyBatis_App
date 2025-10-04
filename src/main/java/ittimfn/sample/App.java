package ittimfn.sample;

import ittimfn.usemybatis.service.SampleService;

import java.util.Arrays;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        SampleService service = new SampleService();
        service.selectById(1);
        service.selectAll();
        service.selectInId(Arrays.asList(1, 3));
    }
}
