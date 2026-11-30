package cricket.jmoore.kafka.connect.transforms;

import io.confluent.kafka.serializers.AbstractKafkaSchemaSerDeConfig;

public enum Constants {

    SOURCE_PREFIX {
      @Override
      public String toString() {
          return "source.";
      }
    },
    TARGET_PREFIX {
        @Override
        public String toString() {
            return "target.";
        }
    },
    SOURCE_SCHEMA_REGISTRY_URL {
        @Override
        public String toString() {
            return SOURCE_PREFIX + AbstractKafkaSchemaSerDeConfig.SCHEMA_REGISTRY_URL_CONFIG;
        }
    },
    SOURCE_BASIC_AUTH_CREDENTIALS_SOURCE {
        @Override
        public String toString() {
            return  SOURCE_PREFIX + AbstractKafkaSchemaSerDeConfig.BASIC_AUTH_CREDENTIALS_SOURCE;
        }
    },
    SOURCE_USER_INFO {
        @Override
        public String toString() {
            return SOURCE_PREFIX + AbstractKafkaSchemaSerDeConfig.USER_INFO_CONFIG;
        }
    },
    TARGET_SCHEMA_REGISTRY_URL {
        @Override
        public String toString() {
            return TARGET_PREFIX + AbstractKafkaSchemaSerDeConfig.SCHEMA_REGISTRY_URL_CONFIG;
        }
    },
    TARGET_BASIC_AUTH_CREDENTIALS_SOURCE {
        @Override
        public String toString() {
            return TARGET_PREFIX + AbstractKafkaSchemaSerDeConfig.BASIC_AUTH_CREDENTIALS_SOURCE;
        }
    },
    TARGET_USER_INFO {
        @Override
        public String toString() {
            return TARGET_PREFIX + AbstractKafkaSchemaSerDeConfig.USER_INFO_CONFIG;
        }
    },
    SCHEMA_CAPACITY {
        @Override
        public String toString() {
            return "schema.capacity";
        }
    },
    TRANSFER_KEYS {
        @Override
        public String toString() {
            return "transfer.message.keys";
        }
    },
    INCLUDE_HEADERS {
        @Override
        public String toString() {
            return  "include.message.headers";
        }
    }
}