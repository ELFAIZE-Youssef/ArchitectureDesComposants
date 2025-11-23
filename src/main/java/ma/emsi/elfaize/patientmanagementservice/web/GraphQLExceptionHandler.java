package ma.emsi.elfaize.patientmanagementservice.web;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.stereotype.Component;

@Component
public class GraphQLExceptionHandler extends DataFetcherExceptionResolverAdapter {

    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        // Retourne une erreur simplifiée, sans métadonnées techniques
        return GraphqlErrorBuilder.newError()
                .message(ex.getMessage())
                .build();
    }
}



