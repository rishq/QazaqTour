package defpackage;

import com.alltrails.model.rpc.Error;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ita {
    public static final int $stable = 8;
    private final List<Error> errors;

    /* JADX WARN: Multi-variable type inference failed */
    public ita(List<? extends Error> list) {
        list.getClass();
        this.errors = list;
    }

    public final List<Error> getErrors() {
        return this.errors;
    }
}
