package com.arqnova.modelo.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UmlBackendGenerationRequest(
        String projectName,
        String basePackage,
        Boolean includeBasicConfig,
        UmlModel model
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record UmlModel(List<UmlClass> classes, List<UmlRelation> relations) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record UmlClass(String id, String name, List<UmlAttribute> attributes, Boolean isAbstract, List<UmlOperation> methods) {
        public UmlClass(String id, String name, List<UmlAttribute> attributes, Boolean isAbstract) {
            this(id, name, attributes, isAbstract, null);
        }
        public UmlClass(String id, String name, List<UmlAttribute> attributes) {
            this(id, name, attributes, null, null);
        }
    }
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record UmlOperation(String name, String parameters, String returnType, String visibility) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record UmlAttribute(String id, String name, String type, Boolean isPrimaryKey, String visibility) {
        public UmlAttribute(String id, String name, String type, Boolean isPrimaryKey) {
            this(id, name, type, isPrimaryKey, null);
        }
    }
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record UmlRelation(String id, String sourceId, String targetId, String type,
                              String label, String sourceMultiplicity, String targetMultiplicity) {}
}
