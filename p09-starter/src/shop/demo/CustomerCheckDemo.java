package shop.demo;

import shop.model.Customer;

/** Demo validasi Customer.Builder untuk Bagian E. */
public class CustomerCheckDemo
{
    public static void main(String[] args)
    {
        tryBuild(
            "Pelanggan tanpa nama",
            () -> new Customer.Builder("", "082290603227").build()
        );
        tryBuild(
            "Nomor HP salah",
            () -> new Customer.Builder("Rina", "12345").build()
        );

        Customer rina = new Customer.Builder("Rina", "082290603227")
            .email("althafmain@gmail.com")
            .build();

        System.out.println(
            "Berhasil: " + rina.getName()
            + " (" + rina.getMemberLevel() + "), "
            + rina.getEmail()
        );
    }

    private static void tryBuild(String label, Runnable action)
    {
        try
        {
            action.run();
            System.out.println(
                label + ": DITERIMA (seharusnya ditolak!)"
            );
        }
        catch (IllegalStateException e)
        {
            System.out.println(
                label + ": ditolak -> " + e.getMessage()
            );
        }
    }
}
