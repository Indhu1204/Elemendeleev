import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;

public class ElementDatabase {
    private static List<Element> elements = new ArrayList<>();

    static {
        elements = loadElements();
    }

    private static List<Element> loadElements() {
        List<Element> elementList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("elements.csv"))) {
            String line = br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] parts = parseCSVLine(line);
                if (parts.length == 19) {
                    String name = parts[0];
                    String symbol = parts[1];
                    int atomicNumber = Integer.parseInt(parts[2]);
                    String block = parts[3];
                    int period = Integer.parseInt(parts[4]);
                    int group = Integer.parseInt(parts[5]);
                    boolean isMetal = Boolean.parseBoolean(parts[6]);
                    boolean isSolidAtRoomTemp = Boolean.parseBoolean(parts[7]);
                    boolean isNaturallyOccurring = Boolean.parseBoolean(parts[8]);
                    boolean isRadioactive = Boolean.parseBoolean(parts[9]);
                    boolean discoveredBefore1900 = Boolean.parseBoolean(parts[10]);
                    boolean isMagnetic = Boolean.parseBoolean(parts[11]);
                    boolean usedInElectronics = Boolean.parseBoolean(parts[12]);
                    boolean usedInMedicine = Boolean.parseBoolean(parts[13]);
                    boolean isNobleGas = Boolean.parseBoolean(parts[14]);
                    boolean isHalogen = Boolean.parseBoolean(parts[15]);
                    boolean isAlkaliMetal = Boolean.parseBoolean(parts[16]);
                    boolean usedInConstruction = Boolean.parseBoolean(parts[17]);
                    String funFact = parts[18];
                    elementList.add(new Element(name, symbol, atomicNumber, block, period, group,
                                                isMetal, isSolidAtRoomTemp, isNaturallyOccurring,
                                                isRadioactive, discoveredBefore1900, isMagnetic,
                                                usedInElectronics, usedInMedicine, isNobleGas,
                                                isHalogen, isAlkaliMetal, usedInConstruction, funFact));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: elements.csv file not found. Returning empty list.");
            return new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error reading elements.csv: " + e.getMessage());
            return new ArrayList<>();
        }
        return elementList;
    }

    private static String[] parseCSVLine(String line) {
        List<String> fields = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                String field = current.toString();
                if (field.startsWith("\"") && field.endsWith("\"")) {
                    field = field.substring(1, field.length() - 1);
                }
                fields.add(field);
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        String lastField = current.toString();
        if (lastField.startsWith("\"") && lastField.endsWith("\"")) {
            lastField = lastField.substring(1, lastField.length() - 1);
        }
        fields.add(lastField);
        return fields.toArray(new String[0]);
    }

    public static List<Element> getElements() {
        return new ArrayList<>(elements);
    }
}