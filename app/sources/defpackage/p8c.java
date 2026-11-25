package defpackage;

import com.alltrails.model.rpc.Error;
import com.alltrails.model.rpc.ErrorCollection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p8c {
    public final p7c a;

    public p8c(p7c p7cVar) {
        this.a = p7cVar;
    }

    public static String a(ErrorCollection errorCollection) {
        StringBuilder sb = new StringBuilder();
        if (errorCollection != null && errorCollection.getErrors() != null && errorCollection.getErrors().size() > 0) {
            Error error = errorCollection.getErrors().get(0);
            if (error.getCode() != null) {
                sb.append(error.getCode());
                sb.append(": ");
            }
            if (error.getMessage() != null) {
                sb.append(error.getMessage());
            }
            if (error.getTarget() != null) {
                sb.append(error.getTarget());
            }
            y.b("FacebookConnectionWorker", "Error logging into AT services", new Exception(errorCollection.toString()));
        }
        return sb.toString();
    }
}
