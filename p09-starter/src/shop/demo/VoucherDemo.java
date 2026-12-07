package shop.demo;

import shop.model.Voucher;

/** Demo pembuatan voucher sah dan tidak sah (Tantangan). */
public class VoucherDemo
{
    public static void main(String[] args)
    {
        Voucher valid = new Voucher.Builder("KOPI20", 20)
            .minimumPurchase(100_000)
            .description("Diskon 20% minimal belanja Rp100.000")
            .build();

        System.out.println(
            "Voucher sah: " + valid.getCode()
            + " (" + valid.getPercent() + "%)"
            + " - " + valid.getDescription()
        );

        try
        {
            Voucher invalid = new Voucher.Builder("DISKON80", 80)
                .build();
            System.out.println("Voucher tidak sah diterima: " + invalid.getCode());
        }
        catch (IllegalStateException e)
        {
            System.out.println(
                "Voucher tidak sah ditolak -> " + e.getMessage()
            );
        }
    }
}
