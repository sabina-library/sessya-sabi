using System;


public interface IOrder
{
    void ProcessOrder();
    double CalculateTotal();
    void GenerateInvoice();
}


public class PhysicalOrder : IOrder
{
    public void ProcessOrder()
    {
        Console.WriteLine("Обработка заказа физического товара");
    }

    public double CalculateTotal()
    {
        return 15000;
    }

    public void GenerateInvoice()
    {
        Console.WriteLine("Счет для физического товара создан");
    }
}


public class DigitalOrder : IOrder
{
    public void ProcessOrder()
    {
        Console.WriteLine("Обработка цифрового товара");
    }

    public double CalculateTotal()
    {
        return 8000;
    }

    public void GenerateInvoice()
    {
        Console.WriteLine("Счет для цифрового товара создан");
    }
}


public class SubscriptionOrder : IOrder
{
    public void ProcessOrder()
    {
        Console.WriteLine("Обработка подписки");
    }

    public double CalculateTotal()
    {
        return 5000;
    }

    public void GenerateInvoice()
    {
        Console.WriteLine("Счет для подписки создан");
    }
}


public class ServiceOrder : IOrder
{
    public void ProcessOrder()
    {
        Console.WriteLine("Обработка услуги");
    }

    public double CalculateTotal()
    {
        return 12000;
    }

    public void GenerateInvoice()
    {
        Console.WriteLine("Счет для услуги создан");
    }
}


public class OrderFactory
{
    public static IOrder CreateOrder(string type)
    {
        switch (type)
        {
            case "physical":
                return new PhysicalOrder();

            case "digital":
                return new DigitalOrder();

            case "subscription":
                return new SubscriptionOrder();

            case "service":
                return new ServiceOrder();

            default:
                throw new Exception("Неизвестный тип заказа");
        }
    }
}


class Program
{
    static void Main()
    {
        IOrder order;

        order = OrderFactory.CreateOrder("digital");

        order.ProcessOrder();

        Console.WriteLine("Итоговая сумма: " + order.CalculateTotal());

        order.GenerateInvoice();
    }
}

void main() {
}

