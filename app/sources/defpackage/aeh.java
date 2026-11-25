package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface aeh extends zdh {
    Object call(Object... objArr);

    Object callBy(Map map);

    String getName();

    List getParameters();

    fgh getReturnType();

    List getTypeParameters();

    sgh getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
