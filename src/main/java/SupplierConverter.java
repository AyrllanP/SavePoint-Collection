import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

import domain.Supplier;
import persistence.SupplierPersistence;

@FacesConverter(value = "supplierConverter")
public class SupplierConverter implements Converter {

	private SupplierPersistence persistence = new SupplierPersistence();
	
    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        
        try {
            Long id = Long.valueOf(value);
            return persistence.loadById(id);
        } catch (Exception e) {
        	System.err.print("Erro no Converter as object: " + e);
            return null;
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null || value.toString().isEmpty()) {
            return "";
        }
        
        try {       	
            Object id = ((Supplier) value).getId();                       
            return (id != null) ? String.valueOf(id) : "";
        } catch (Exception e) {
        	System.err.print("Erro no Converter as String: " + e);
            return "";
        }
    }
}