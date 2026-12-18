import tasks.Checks;

public class Main {
    public static void main(String[] args) {
        Checks checks = new Checks();
        tasks.t01page.Tests.run(checks);
        tasks.t02stock.Tests.run(checks);
        tasks.t03rates.Tests.run(checks);
        tasks.t04importer.Tests.run(checks);
        tasks.t05config.Tests.run(checks);
        tasks.t06report.Tests.run(checks);
        tasks.t07job.Tests.run(checks);
        tasks.t08delivery.Tests.run(checks);
        tasks.t09worker.Tests.run(checks);
        tasks.t10orders.Tests.run(checks);
        if (!checks.summary()) System.exit(1);
    }
}
