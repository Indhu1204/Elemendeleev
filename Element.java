public class Element {
    private String name;
    private String symbol;
    private int atomicNumber;
    private String block; // "s", "p", "d"
    private int period;
    private int group;
    private boolean isMetal;
    private boolean isSolidAtRoomTemp;
    private boolean isNaturallyOccurring;
    private boolean isRadioactive;
    private boolean discoveredBefore1900;
    private boolean isMagnetic;
    private boolean usedInElectronics;
    private boolean usedInMedicine;
    private boolean isNobleGas;
    private boolean isHalogen;
    private boolean isAlkaliMetal;
    private boolean usedInConstruction;
    private String funFact;

    public Element(String name, String symbol, int atomicNumber, String block, int period, int group,
                   boolean isMetal, boolean isSolidAtRoomTemp, boolean isNaturallyOccurring,
                   boolean isRadioactive, boolean discoveredBefore1900, boolean isMagnetic,
                   boolean usedInElectronics, boolean usedInMedicine, boolean isNobleGas,
                   boolean isHalogen, boolean isAlkaliMetal, boolean usedInConstruction, String funFact) {
        this.name = name;
        this.symbol = symbol;
        this.atomicNumber = atomicNumber;
        this.block = block;
        this.period = period;
        this.group = group;
        this.isMetal = isMetal;
        this.isSolidAtRoomTemp = isSolidAtRoomTemp;
        this.isNaturallyOccurring = isNaturallyOccurring;
        this.isRadioactive = isRadioactive;
        this.discoveredBefore1900 = discoveredBefore1900;
        this.isMagnetic = isMagnetic;
        this.usedInElectronics = usedInElectronics;
        this.usedInMedicine = usedInMedicine;
        this.isNobleGas = isNobleGas;
        this.isHalogen = isHalogen;
        this.isAlkaliMetal = isAlkaliMetal;
        this.usedInConstruction = usedInConstruction;
        this.funFact = funFact;
    }

    // Getters
    public String getName() { return name; }
    public String getSymbol() { return symbol; }
    public int getAtomicNumber() { return atomicNumber; }
    public String getBlock() { return block; }
    public int getPeriod() { return period; }
    public int getGroup() { return group; }
    public boolean isMetal() { return isMetal; }
    public boolean isSolidAtRoomTemp() { return isSolidAtRoomTemp; }
    public boolean isNaturallyOccurring() { return isNaturallyOccurring; }
    public boolean isRadioactive() { return isRadioactive; }
    public boolean isDiscoveredBefore1900() { return discoveredBefore1900; }
    public boolean isMagnetic() { return isMagnetic; }
    public boolean isUsedInElectronics() { return usedInElectronics; }
    public boolean isUsedInMedicine() { return usedInMedicine; }
    public boolean isNobleGas() { return isNobleGas; }
    public boolean isHalogen() { return isHalogen; }
    public boolean isAlkaliMetal() { return isAlkaliMetal; }
    public boolean isUsedInConstruction() { return usedInConstruction; }
    public String getFunFact() { return funFact; }

    @Override
    public String toString() {
        return name + " (" + symbol + ", " + atomicNumber + ")";
    }
}