//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import com._1c.v8.ibis.admin.*;
import com._1c.v8.ibis.admin.client.AgentAdminConnector;

import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {

        System.out.println("[DEBUG] Script started");
        AgentAdminConnector connector = new AgentAdminConnector(1000000);

        try
        {
            //=============SERVER====================================
            //IAgentAdminConnection connection = connector.connect("WIN-9MDALUGK06R", 1545);
            //String uuidString = "745e1452-7e0b-4526-a566-59e6ff02c997"; // Иденцифецируем UUID нужного кластера
            //========================================================

            IAgentAdminConnection connection = connector.connect("localhost", 1545); // Подключемся к кластеру серверов
            String uuidString = "c55f192d-2403-47b8-934e-63626472396f"; // Иденцифецируем UUID нужного кластера

            UUID uuid = UUID.fromString(uuidString); // Парсим
            connection.authenticateAgent("admin", "123");
            connection.authenticate(uuid, "admin", "123"); // Авторизируем администратора КЛАСТЕРА
            Scanner scanner = new Scanner(System.in);

            boolean isWork = true;

            while(isWork){

                System.out.println("Выберитие интерфейс");
                System.out.println("[1] IResourceConsumptionLimit");
                System.out.println("[2] IWorkingServerInfo");
                System.out.println("[3] IClusterManagerInfo");
                System.out.println("[4] ISecurityProfileVirtualDirectory");

                int choice = scanner.nextInt();

                switch (choice)
                {
                    case 0:
                        System.out.println("Goodbye!");
                        isWork = false;
                        break;
                    case 1: {

                        var item = connection.getResourceConsumptionLimits(uuid);

                        System.out.println(item);

                        var resourceConsumptionLimitInfo = connection.getResourceConsumptionLimitInfo(uuid, "name");

                        System.out.println("Имя счетчика ресурсов: " + resourceConsumptionLimitInfo.getName());
                        System.out.println("Описание: " + resourceConsumptionLimitInfo.getDescription());
                        System.out.println("Имя счетчика ресурсов: " + resourceConsumptionLimitInfo.getCounter());
                        System.out.println("Тип действия: " + resourceConsumptionLimitInfo.getAction());
                        System.out.println("Предельное значение длительности вызовов сервера: " + resourceConsumptionLimitInfo.getDuration());
                        System.out.println("Предельное значение времени ЦП для вызовов сервера: " + resourceConsumptionLimitInfo.getCpuTime());
                        System.out.println("Предельное значение использования памяти сеанса: " + resourceConsumptionLimitInfo.getMemory());
                        System.out.println("Предельное значение продолжительности вызовов СУБД: " + resourceConsumptionLimitInfo.getDbmsBytes());
                        System.out.println("Предельное значение продолжительности вызова службы: " + resourceConsumptionLimitInfo.getDurationService());
                        System.out.println("Предельное значение количества вызовов: " + resourceConsumptionLimitInfo.getCalls());
                        System.out.println("Предельное значение количества активных сеансов: " + resourceConsumptionLimitInfo.getActiveSessionCount());
                        System.out.println("Предельное значение количества сеансов: " + resourceConsumptionLimitInfo.getSessionCount());
                        System.out.println("Текст сообщения об ошибке для пользователей: " + resourceConsumptionLimitInfo.getMessage());

                        break;
                    }
                    case 2:
                    {
                        var item = connection.getWorkingServers(uuid);

                        System.out.println(item);

                        var workingServerInfo = connection.getWorkingServerInfo(uuid, UUID.fromString("af047d41-64be-4988-ab5e-911b23a31139"));

                        System.out.println("Идентификатор рабочего сервера: " + workingServerInfo.getWorkingServerId());
                        System.out.println("Имя рабочего компьютера сервера или IP-адрес: " + workingServerInfo.getHostName());
                        System.out.println("Номер основного IP-порта серверного агента: " + workingServerInfo.getMainPort());
                        System.out.println("Имя сервера: " + workingServerInfo.getName());
                        System.out.println();
                        System.out.println("Максимально допустимое количество информационных баз для каждого процесса: " + workingServerInfo.getInfoBasesPerWorkingProcessLimit());
                        System.out.println("Максимальный объём памяти, доступный для процессов: " + workingServerInfo.getWorkingProcessMemoryLimit());
                        System.out.println("Максимальное количество подключений для каждого процесса: " + workingServerInfo.getConnectionsPerWorkingProcessLimit());
                        System.out.println("Номер порта главного менеджера кластера: " + workingServerInfo.getClusterMainPort());
                        System.out.println("Список диапазонов рабочих портов сервера: " + workingServerInfo.getPortRanges());
                        System.out.println("Безопасный объем памяти для каждого вызова (в байтах): " + workingServerInfo.getSafeCallMemoryLimit());
                        System.out.println("Безопасное ограничение объема памяти для каждого рабочего процесса на сервере:" + workingServerInfo.getSafeWorkingProcessesMemoryLimit());
                        System.out.println("Критический объем памяти для всех рабочих процессов и менеджеров кластеров на рабочем сервере:" + workingServerInfo.getCriticalProcessesTotalMemory());
                        System.out.println("Временно разрешенный объем памяти для рабочих процессов и менеджеров кластеров на рабочем сервере: " + workingServerInfo.getTemporaryAllowedProcessesTotalMemory());
                        System.out.println("Максимальное время, в течение которого рабочие процессы и менеджеры кластеров превышают временно разрешенный объем памяти: " + workingServerInfo.getTemporaryAllowedProcessesTotalMemoryTimeLimit());

                        break;
                    }
                    case 3:
                    {
                        var item = connection.getClusterManagers(uuid);
                        System.out.println(item);
                        var clusterManager = connection.getClusterManagerInfo(uuid, UUID.fromString("66e94f90-44f2-41a9-a480-884fdc5ff12d"));
                        System.out.println(": " + clusterManager.getHostName());
                        break;
                    }
                    case 4:{
                        var item = connection.getSecurityProfileVirtualDirectories(uuid,"name");
                        System.out.println(item);

                        break;
                    }
                }
            }

        }
        catch (AgentAdminConnectionException e)
        {
            System.out.println("Exception - AgentAdminConnectionException. \n" + e.toString());
        }
    }
}