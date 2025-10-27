public class PetMachine {

    private boolean clean = true;
    private int water = 30;
    private int shampoo = 10;
    private Pet pet;

    public void takeAShower() {
        if (this.pet == null) {
            System.out.println("Coloque o pet na máquina para iniciar o banho");
            return;
        }

        if (water < 10 || shampoo < 2) {
            System.out.println("A máquina não tem recursos suficientes (água ou shampoo)!");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        this.clean = false;
        System.out.println("O pet " + pet.getName() + " está limpo!");
    }

    public void addWater() {
        if (water >= 30) {
            System.out.println("A capacidade de água da máquina está no máximo");
            return;
        }
        water += 2;
        System.out.println("Água adicionada! Agora a máquina tem " + water + " litros.");
    }

    public void addShampoo() {
        if (shampoo >= 10) {
            System.out.println("A capacidade de shampoo da máquina está no máximo");
            return;
        }
        shampoo += 2;
        System.out.println("Shampoo adicionado! Agora a máquina tem " + shampoo + " litros.");
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void setPet(Pet pet) {
        if (!clean) {
            System.out.println("A máquina está suja! É necessário limpá-la antes de colocar o pet.");
            return;
        }

        if (hasPet()) {
            System.out.println("O pet " + this.pet.getName() + " já está na máquina no momento!");
            return;
        }

        this.pet = pet;
        System.out.println("O pet " + pet.getName() + " foi colocado na máquina.");
    }

    public void removePet() {
        if (pet == null) {
            System.out.println("Não há pet na máquina.");
            return;
        }

        this.clean = this.pet.isClean();
        System.out.println("O pet " + this.pet.getName() + " foi retirado da máquina.");
        this.pet = null;
    }

    public void wash() {
        if (water < 10 || shampoo < 2) {
            System.out.println("Não há recursos suficientes para limpar a máquina!");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.println("A máquina foi limpa e está pronta para uso!");
    }
}