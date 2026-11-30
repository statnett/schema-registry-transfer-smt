/* Licensed under Apache-2.0 */
package cricket.jmoore.kafka.connect.transforms;

import org.apache.kafka.connect.data.Schema;

public class ConnectSchemaUtil {

    private ConnectSchemaUtil() {
        // This utility class should not be instantiated
    }

    public static boolean isBytesSchema(Schema connectSchema) {
        if (connectSchema == null) {
            return false;
        }
        return connectSchema.type() == Schema.BYTES_SCHEMA.type() ||
                connectSchema.type() == Schema.OPTIONAL_BYTES_SCHEMA.type();
    }
}
