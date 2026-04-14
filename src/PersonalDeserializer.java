import com.google.gson.*;
import java.lang.reflect.Type;

// Custom deserializer – läser "typ"-fältet och skapar rätt underklass
public class PersonalDeserializer implements JsonDeserializer<Personal> {

    @Override
    public Personal deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext ctx)
            throws JsonParseException {

        JsonObject obj = json.getAsJsonObject();
        String typ = obj.get("typ").getAsString();

        if (typ.equals("Programmerare")) {
            return ctx.deserialize(obj, Programmerare.class);
        } else if (typ.equals("Projektledare")) {
            return ctx.deserialize(obj, Projektledare.class);
        } else {
            throw new JsonParseException("Okänd typ: " + typ);
        }
    }
}
