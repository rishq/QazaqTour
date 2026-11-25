package androidx.media3.exoplayer.source;

import androidx.media3.common.ParserException;
import defpackage.cqs;
import defpackage.sfg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class UnrecognizedInputFormatException extends ParserException {
    public final sfg d;

    public UnrecognizedInputFormatException(String str, cqs cqsVar) {
        super(str, null, false, 1);
        this.d = sfg.u(cqsVar);
    }

    @Override // androidx.media3.common.ParserException, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        sfg sfgVar = this.d;
        if (sfgVar.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + sfgVar;
    }
}
