package org.example;

import com.sun.management.OperatingSystemMXBean;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.management.ManagementFactory;
import java.net.InetAddress;

@WebServlet(name = "computerDetailsServlet", value = "/computer-details")
public class ComputerDetailsServlet extends HttpServlet {

    private OperatingSystemMXBean osBean;

    public void init() {
        osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        long totalRam = osBean.getTotalMemorySize() / (1024 * 1024);
        long freeRam = osBean.getFreeMemorySize() / (1024 * 1024);
        long totalSwap = osBean.getTotalSwapSpaceSize() / (1024 * 1024);
        long freeSwap = osBean.getFreeSwapSpaceSize() / (1024 * 1024);
        double cpuLoad = osBean.getCpuLoad() * 100;

        int cpu = Runtime.getRuntime().availableProcessors();
        long jvmTotal = Runtime.getRuntime().totalMemory() / (1024 * 1024);
        long jvmFree = Runtime.getRuntime().freeMemory() / (1024 * 1024);
        long jvmMax = Runtime.getRuntime().maxMemory() / (1024 * 1024);

        String hostname = InetAddress.getLocalHost().getHostName();
        String ip = InetAddress.getLocalHost().getHostAddress();

        long uptime = ManagementFactory.getRuntimeMXBean().getUptime() / 1000;
        int threads = ManagementFactory.getThreadMXBean().getThreadCount();

        File disk = new File("C:\\");
        long diskTotal = disk.getTotalSpace() / (1024 * 1024 * 1024);
        long diskFree = disk.getFreeSpace() / (1024 * 1024 * 1024);

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Computer details</h1>");
        out.println("<table border=\"2\">");
        out.println("<tr><th>Key</th><th>Value</th></tr>");

        out.println("<tr><td>Hostname</td><td>" + hostname + "</td></tr>");
        out.println("<tr><td>IP Address</td><td>" + ip + "</td></tr>");
        out.println("<tr><td>OS</td><td>" + System.getProperty("os.name")
                + " " + System.getProperty("os.version") + "</td></tr>");
        out.println("<tr><td>Architecture</td><td>" + System.getProperty("os.arch") + "</td></tr>");
        out.println("<tr><td>User</td><td>" + System.getProperty("user.name") + "</td></tr>");
        out.println("<tr><td>CPU cores</td><td>" + cpu + "</td></tr>");
        String cpuLoadStr = cpuLoad < 0 ? "N/A" : String.format("%.1f%%", cpuLoad * 100);
        out.println("<tr><td>CPU Load</td><td>" + cpuLoadStr + "</td></tr>");
        out.println("<tr><td>Total RAM</td><td>" + totalRam + " MB</td></tr>");
        out.println("<tr><td>Free RAM</td><td>" + freeRam + " MB</td></tr>");
        out.println("<tr><td>Used RAM</td><td>" + (totalRam - freeRam) + " MB</td></tr>");
        out.println("<tr><td>Total Swap</td><td>" + totalSwap + " MB</td></tr>");
        out.println("<tr><td>Free Swap</td><td>" + freeSwap + " MB</td></tr>");
        out.println("<tr><td>Disk Total (C:)</td><td>" + diskTotal + " GB</td></tr>");
        out.println("<tr><td>Disk Free (C:)</td><td>" + diskFree + " GB</td></tr>");
        out.println("<tr><td>Java version</td><td>" + System.getProperty("java.version") + "</td></tr>");
        out.println("<tr><td>Java vendor</td><td>" + System.getProperty("java.vendor") + "</td></tr>");
        out.println("<tr><td>JVM Total Memory</td><td>" + jvmTotal + " MB</td></tr>");
        out.println("<tr><td>JVM Free Memory</td><td>" + jvmFree + " MB</td></tr>");
        out.println("<tr><td>JVM Max Memory</td><td>" + jvmMax + " MB</td></tr>");
        out.println("<tr><td>Server Uptime</td><td>" + uptime + " sec</td></tr>");
        out.println("<tr><td>Active Threads</td><td>" + threads + "</td></tr>");

        out.println("</table>");
        out.println("</body></html>");
    }

    public void destroy() {
    }
}
