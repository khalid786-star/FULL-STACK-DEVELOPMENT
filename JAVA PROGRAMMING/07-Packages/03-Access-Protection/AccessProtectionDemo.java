// Purpose: Demonstrate public, protected, default, and private access modifiers inside a package.
package college.access;

public class AccessProtectionDemo {
    public String publicInfo = "Public visible everywhere";
    protected String protectedInfo = "Protected visible in package/subclass";
    String defaultInfo = "Package-private visible in same package";
    private String privateInfo = "Private visible inside same class only";

    public static void main(String[] args) {
        AccessProtectionDemo obj = new AccessProtectionDemo();
        System.out.println("=== Access Protection ===");
        System.out.println(obj.publicInfo);
        System.out.println(obj.protectedInfo);
        System.out.println(obj.defaultInfo);
        System.out.println(obj.privateInfo);
    }
}
/* Expected Output:
=== Access Protection ===
Public visible everywhere
Protected visible in package/subclass
Package-private visible in same package
Private visible inside same class only
*/
