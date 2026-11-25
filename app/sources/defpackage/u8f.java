package defpackage;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u8f implements tl6 {
    public static final usk d;
    public final Gson b;
    public final TypeAdapter c;

    static {
        Pattern pattern = usk.e;
        d = eo1.s("application/json; charset=UTF-8");
    }

    public u8f(Gson gson, TypeAdapter typeAdapter) {
        this.b = gson;
        this.c = typeAdapter;
    }

    @Override // defpackage.tl6
    public final Object Q(Object obj) throws IOException {
        fm3 fm3Var = new fm3();
        JsonWriter jsonWriterNewJsonWriter = this.b.newJsonWriter(new OutputStreamWriter(fm3Var.outputStream(), StandardCharsets.UTF_8));
        this.c.write(jsonWriterNewJsonWriter, obj);
        jsonWriterNewJsonWriter.close();
        return t6t.create(d, fm3Var.o0(fm3Var.c));
    }
}
