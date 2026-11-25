package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class tht {
    public static final void a(fet fetVar) {
        String strContentPrivacy;
        String associatedRecordingName;
        fetVar.getClass();
        fet.b associatedRecording = fetVar.getAssociatedRecording();
        long associatedRecordingRemoteId = associatedRecording != null ? associatedRecording.id : fetVar.getAssociatedRecordingRemoteId();
        fet.b associatedRecording2 = fetVar.getAssociatedRecording();
        if (associatedRecording2 == null || (strContentPrivacy = associatedRecording2.contentPrivacy) == null) {
            strContentPrivacy = fetVar.contentPrivacy();
        }
        fet.b associatedRecording3 = fetVar.getAssociatedRecording();
        if (associatedRecording3 == null || (associatedRecordingName = associatedRecording3.name) == null) {
            associatedRecordingName = fetVar.getAssociatedRecordingName();
            associatedRecordingName.getClass();
        }
        fetVar.setAssociatedRecordingData(associatedRecordingRemoteId, strContentPrivacy, associatedRecordingName);
    }

    public static final dot b(fet fetVar) {
        fetVar.getClass();
        List<dot> replies = fetVar.getReplies();
        Object next = null;
        if (replies == null) {
            return null;
        }
        Iterator<T> it = replies.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String str = ((dot) next).e;
                do {
                    Object next2 = it.next();
                    String str2 = ((dot) next2).e;
                    if (str.compareTo(str2) < 0) {
                        next = next2;
                        str = str2;
                    }
                } while (it.hasNext());
            }
        }
        return (dot) next;
    }
}
