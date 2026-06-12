package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ChannelCoroutine;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectBuilder;
import kotlinx.coroutines.selects.SelectBuilderImpl;

/* JADX INFO: compiled from: Combine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001an\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006\"\u0004\b\u0002\u0010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00032(\u0010\t\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u001a\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f*\u00020\u00102\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000f*\u00020\u00102\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a\u008e\u0001\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u0002H\u00040\u00152\u0014\u0010\u0016\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00030\u00172\u0014\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00140\u00170\u001929\u0010\t\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\u001aH\u0081@ø\u0001\u0000¢\u0006\u0002\u0010\u001b\u001a¢\u0001\u0010\u001c\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00032W\u0010\t\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0015\u0012\u0013\u0012\u0011H\u0005¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u0011H\u0006¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f¢\u0006\u0002\b\u001aH\u0080@ø\u0001\u0000¢\u0006\u0002\u0010$\u001av\u0010%\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020\u00130&2\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0004\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001923\b\b\u0010%\u001a-\b\u0001\u0012\u0013\u0012\u00110\f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0+H\u0082\bø\u0001\u0000¢\u0006\u0002\u0010-\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"getNull", "Lkotlinx/coroutines/internal/Symbol;", "zipImpl", "Lkotlinx/coroutines/flow/Flow;", "R", "T1", "T2", "flow", "flow2", "transform", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "asChannel", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/CoroutineScope;", "asFairChannel", "combineInternal", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "flows", "", "arrayFactory", "Lkotlin/Function0;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/FlowCollector;[Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "combineTransformInternal", "first", "second", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "a", "b", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onReceive", "Lkotlinx/coroutines/selects/SelectBuilder;", "isClosed", "", "channel", "onClosed", "Lkotlin/Function2;", "value", "(Lkotlinx/coroutines/selects/SelectBuilder;ZLkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 15})
public final class CombineKt {
    public static final Symbol getNull() {
        return NullSurrogateKt.NULL;
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {144}, m = "invokeSuspend", n = {"$this$coroutineScope", "firstChannel", "secondChannel", "firstValue", "secondValue", "firstIsClosed", "secondIsClosed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class C01542 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $first;
        final /* synthetic */ Flow $second;
        final /* synthetic */ FlowCollector $this_combineTransformInternal;
        final /* synthetic */ Function4 $transform;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        private CoroutineScope p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01542(FlowCollector flowCollector, Flow flow, Flow flow2, Function4 function4, Continuation continuation) {
            super(2, continuation);
            this.$this_combineTransformInternal = flowCollector;
            this.$first = flow;
            this.$second = flow2;
            this.$transform = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C01542 c01542 = new C01542(this.$this_combineTransformInternal, this.$first, this.$second, this.$transform, completion);
            c01542.p$ = (CoroutineScope) obj;
            return c01542;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C01542) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(12:16|(1:49)|17|18|47|19|(1:21)(3:22|23|24)|25|(1:27)(2:45|28)|38|(1:40)|(1:42)(16:43|44|9|(1:11)|16|49|17|18|47|19|(0)(0)|25|(0)(0)|38|(0)|(0)(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0134, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0144, code lost:
        
            r18 = r13;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00d0 A[Catch: all -> 0x0134, TRY_LEAVE, TryCatch #1 {all -> 0x0134, blocks: (B:19:0x00c4, B:22:0x00d0), top: B:47:0x00c4 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0153  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0158 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0159 -> B:44:0x0165). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            ReceiveChannel receiveChannel;
            Ref.ObjectRef objectRef;
            Ref.BooleanRef booleanRef;
            Ref.ObjectRef objectRef2;
            Ref.BooleanRef booleanRef2;
            Object obj2;
            C01542 c01542;
            ReceiveChannel receiveChannel2;
            SelectBuilderImpl selectBuilderImpl;
            C01542 c015422;
            C01542 c015423;
            CoroutineScope coroutineScope2;
            ReceiveChannel receiveChannel3;
            ReceiveChannel receiveChannel4;
            Ref.ObjectRef objectRef3;
            Ref.ObjectRef objectRef4;
            Object result;
            boolean z;
            boolean z2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope3 = this.p$;
                ReceiveChannel receiveChannelAsFairChannel = CombineKt.asFairChannel(coroutineScope3, this.$first);
                ReceiveChannel receiveChannelAsFairChannel2 = CombineKt.asFairChannel(coroutineScope3, this.$second);
                Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                objectRef5.element = null;
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                objectRef6.element = null;
                Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                booleanRef3.element = false;
                Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
                booleanRef4.element = false;
                coroutineScope = coroutineScope3;
                receiveChannel = receiveChannelAsFairChannel2;
                objectRef = objectRef5;
                booleanRef = booleanRef3;
                objectRef2 = objectRef6;
                booleanRef2 = booleanRef4;
                obj2 = coroutine_suspended;
                c01542 = this;
                receiveChannel2 = receiveChannelAsFairChannel;
                if (!booleanRef.element) {
                }
                c01542.L$0 = coroutineScope;
                c01542.L$1 = receiveChannel2;
                c01542.L$2 = receiveChannel;
                c01542.L$3 = objectRef;
                c01542.L$4 = objectRef2;
                c01542.L$5 = booleanRef;
                c01542.L$6 = booleanRef2;
                c01542.L$7 = c01542;
                c01542.label = i2;
                C01542 c015424 = c01542;
                SelectBuilderImpl selectBuilderImpl2 = new SelectBuilderImpl(c015424);
                SelectBuilderImpl selectBuilderImpl3 = selectBuilderImpl2;
                z = booleanRef.element;
                selectBuilderImpl = selectBuilderImpl2;
                c015422 = c015424;
                c015423 = c01542;
                coroutineScope2 = coroutineScope;
                receiveChannel3 = receiveChannel2;
                receiveChannel4 = receiveChannel;
                objectRef3 = objectRef;
                CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1(null, c01542, booleanRef, receiveChannel2, objectRef, objectRef2, booleanRef2, receiveChannel4);
                if (z) {
                }
                z2 = booleanRef2.element;
                CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3(null, c015423, booleanRef, receiveChannel3, objectRef3, objectRef4, booleanRef2, receiveChannel4);
                if (!z2) {
                }
                result = selectBuilderImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                }
                if (result == obj2) {
                }
            } else if (i == 1) {
                Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) this.L$6;
                Ref.BooleanRef booleanRef6 = (Ref.BooleanRef) this.L$5;
                Ref.ObjectRef objectRef7 = (Ref.ObjectRef) this.L$4;
                Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.L$3;
                ReceiveChannel receiveChannel5 = (ReceiveChannel) this.L$2;
                ReceiveChannel receiveChannel6 = (ReceiveChannel) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                booleanRef2 = booleanRef5;
                booleanRef = booleanRef6;
                objectRef2 = objectRef7;
                objectRef = objectRef8;
                receiveChannel = receiveChannel5;
                receiveChannel2 = receiveChannel6;
                obj2 = coroutine_suspended;
                c01542 = this;
                i2 = 1;
                if (!booleanRef.element && booleanRef2.element) {
                    return Unit.INSTANCE;
                }
                c01542.L$0 = coroutineScope;
                c01542.L$1 = receiveChannel2;
                c01542.L$2 = receiveChannel;
                c01542.L$3 = objectRef;
                c01542.L$4 = objectRef2;
                c01542.L$5 = booleanRef;
                c01542.L$6 = booleanRef2;
                c01542.L$7 = c01542;
                c01542.label = i2;
                C01542 c0154242 = c01542;
                SelectBuilderImpl selectBuilderImpl22 = new SelectBuilderImpl(c0154242);
                try {
                } catch (Throwable th) {
                    th = th;
                    selectBuilderImpl = selectBuilderImpl22;
                    c015422 = c0154242;
                    c015423 = c01542;
                    coroutineScope2 = coroutineScope;
                    receiveChannel3 = receiveChannel2;
                    receiveChannel4 = receiveChannel;
                    objectRef3 = objectRef;
                }
                SelectBuilderImpl selectBuilderImpl32 = selectBuilderImpl22;
                z = booleanRef.element;
                selectBuilderImpl = selectBuilderImpl22;
                c015422 = c0154242;
                c015423 = c01542;
                coroutineScope2 = coroutineScope;
                receiveChannel3 = receiveChannel2;
                receiveChannel4 = receiveChannel;
                objectRef3 = objectRef;
                CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$12 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1(null, c01542, booleanRef, receiveChannel2, objectRef, objectRef2, booleanRef2, receiveChannel4);
                if (z) {
                    objectRef4 = objectRef2;
                } else {
                    objectRef4 = objectRef2;
                    selectBuilderImpl32.invoke(receiveChannel3.getOnReceiveOrNull(), new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$2(combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$12, null, c015423, booleanRef, receiveChannel3, objectRef3, objectRef2, booleanRef2, receiveChannel4));
                }
                z2 = booleanRef2.element;
                CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$32 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3(null, c015423, booleanRef, receiveChannel3, objectRef3, objectRef4, booleanRef2, receiveChannel4);
                if (!z2) {
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        selectBuilderImpl.handleBuilderException(th);
                        result = selectBuilderImpl.getResult();
                        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        }
                        if (result == obj2) {
                        }
                    }
                    selectBuilderImpl32.invoke(receiveChannel4.getOnReceiveOrNull(), new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$4(combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$32, null, c015423, booleanRef, receiveChannel3, objectRef3, objectRef4, booleanRef2, receiveChannel4));
                }
                result = selectBuilderImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(c015422);
                }
                if (result == obj2) {
                    return obj2;
                }
                objectRef2 = objectRef4;
                c01542 = c015423;
                coroutineScope = coroutineScope2;
                receiveChannel2 = receiveChannel3;
                receiveChannel = receiveChannel4;
                objectRef = objectRef3;
                i2 = 1;
                if (!booleanRef.element) {
                }
                c01542.L$0 = coroutineScope;
                c01542.L$1 = receiveChannel2;
                c01542.L$2 = receiveChannel;
                c01542.L$3 = objectRef;
                c01542.L$4 = objectRef2;
                c01542.L$5 = booleanRef;
                c01542.L$6 = booleanRef2;
                c01542.L$7 = c01542;
                c01542.label = i2;
                C01542 c01542422 = c01542;
                SelectBuilderImpl selectBuilderImpl222 = new SelectBuilderImpl(c01542422);
                SelectBuilderImpl selectBuilderImpl322 = selectBuilderImpl222;
                z = booleanRef.element;
                selectBuilderImpl = selectBuilderImpl222;
                c015422 = c01542422;
                c015423 = c01542;
                coroutineScope2 = coroutineScope;
                receiveChannel3 = receiveChannel2;
                receiveChannel4 = receiveChannel;
                objectRef3 = objectRef;
                CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$122 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1(null, c01542, booleanRef, receiveChannel2, objectRef, objectRef2, booleanRef2, receiveChannel4);
                if (z) {
                }
                z2 = booleanRef2.element;
                CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$322 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3(null, c015423, booleanRef, receiveChannel3, objectRef3, objectRef4, booleanRef2, receiveChannel4);
                if (!z2) {
                }
                result = selectBuilderImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                }
                if (result == obj2) {
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static final <T1, T2, R> Object combineTransformInternal(FlowCollector<? super R> flowCollector, Flow<? extends T1> flow, Flow<? extends T2> flow2, Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
        return CoroutineScopeKt.coroutineScope(new C01542(flowCollector, flow, flow2, function4, null), continuation);
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2, reason: invalid class name */
    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0}, l = {146}, m = "invokeSuspend", n = {"$this$coroutineScope", "size", "channels", "latestValues", "isClosed"}, s = {"L$0", "I$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0 $arrayFactory;
        final /* synthetic */ Flow[] $flows;
        final /* synthetic */ FlowCollector $this_combineInternal;
        final /* synthetic */ Function3 $transform;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        private CoroutineScope p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FlowCollector flowCollector, Flow[] flowArr, Function0 function0, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_combineInternal = flowCollector;
            this.$flows = flowArr;
            this.$arrayFactory = function0;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_combineInternal, this.$flows, this.$arrayFactory, this.$transform, completion);
            anonymousClass2.p$ = (CoroutineScope) obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x013e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x014b  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0095 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x013f -> B:50:0x0147). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            CoroutineScope coroutineScope;
            int i;
            ReceiveChannel[] receiveChannelArr;
            Object[] objArr;
            Boolean[] boolArr;
            Object obj2;
            int length;
            int i2;
            boolean z;
            SelectBuilderImpl selectBuilderImpl;
            AnonymousClass2 anonymousClass22;
            AnonymousClass2 anonymousClass23;
            CoroutineScope coroutineScope2;
            int i3;
            ReceiveChannel[] receiveChannelArr2;
            Object result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            int i5 = 1;
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope3 = this.p$;
                int length2 = this.$flows.length;
                ReceiveChannel[] receiveChannelArr3 = new ReceiveChannel[length2];
                for (int i6 = 0; i6 < length2; i6++) {
                    receiveChannelArr3[i6] = CombineKt.asFairChannel(coroutineScope3, this.$flows[Boxing.boxInt(i6).intValue()]);
                }
                Object[] objArr2 = new Object[length2];
                Boolean[] boolArr2 = new Boolean[length2];
                for (int i7 = 0; i7 < length2; i7++) {
                    Boxing.boxInt(i7).intValue();
                    boolArr2[i7] = Boxing.boxBoolean(false);
                }
                anonymousClass2 = this;
                coroutineScope = coroutineScope3;
                i = length2;
                receiveChannelArr = receiveChannelArr3;
                objArr = objArr2;
                boolArr = boolArr2;
                obj2 = coroutine_suspended;
                length = boolArr.length;
                i2 = 0;
                while (true) {
                    if (i2 >= length) {
                    }
                    i2++;
                }
                if (!z) {
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Boolean[] boolArr3 = (Boolean[]) this.L$3;
                Object[] objArr3 = (Object[]) this.L$2;
                ReceiveChannel[] receiveChannelArr4 = (ReceiveChannel[]) this.L$1;
                int i8 = this.I$0;
                CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass2 = this;
                boolArr = boolArr3;
                objArr = objArr3;
                receiveChannelArr = receiveChannelArr4;
                i = i8;
                coroutineScope = coroutineScope4;
                obj2 = coroutine_suspended;
                i5 = 1;
                length = boolArr.length;
                i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = true;
                        break;
                    }
                    if (!Boxing.boxBoolean(boolArr[i2].booleanValue()).booleanValue()) {
                        z = false;
                        break;
                    }
                    i2++;
                }
                if (!z) {
                    anonymousClass2.L$0 = coroutineScope;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.L$1 = receiveChannelArr;
                    anonymousClass2.L$2 = objArr;
                    anonymousClass2.L$3 = boolArr;
                    anonymousClass2.L$4 = anonymousClass2;
                    anonymousClass2.label = i5;
                    AnonymousClass2 anonymousClass24 = anonymousClass2;
                    SelectBuilderImpl selectBuilderImpl2 = new SelectBuilderImpl(anonymousClass24);
                    try {
                    } catch (Throwable th) {
                        th = th;
                        selectBuilderImpl = selectBuilderImpl2;
                        anonymousClass22 = anonymousClass24;
                        anonymousClass23 = anonymousClass2;
                        coroutineScope2 = coroutineScope;
                        i3 = i;
                    }
                    SelectBuilderImpl selectBuilderImpl3 = selectBuilderImpl2;
                    int i9 = 0;
                    while (i9 < i) {
                        boolean zBooleanValue = boolArr[i9].booleanValue();
                        ReceiveChannel receiveChannel = receiveChannelArr[i9];
                        int i10 = i9;
                        selectBuilderImpl = selectBuilderImpl2;
                        anonymousClass22 = anonymousClass24;
                        anonymousClass23 = anonymousClass2;
                        coroutineScope2 = coroutineScope;
                        i3 = i;
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            receiveChannelArr2 = receiveChannelArr;
                            selectBuilderImpl.handleBuilderException(th);
                            result = selectBuilderImpl.getResult();
                            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            }
                            if (result == obj2) {
                            }
                        }
                        CombineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1 combineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1 = new CombineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1(i9, null, anonymousClass2, i, boolArr, receiveChannelArr, objArr);
                        if (zBooleanValue) {
                            receiveChannelArr2 = receiveChannelArr;
                        } else {
                            receiveChannelArr2 = receiveChannelArr;
                            try {
                            } catch (Throwable th3) {
                                th = th3;
                                selectBuilderImpl.handleBuilderException(th);
                                result = selectBuilderImpl.getResult();
                                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                }
                                if (result == obj2) {
                                }
                            }
                            selectBuilderImpl3.invoke(receiveChannel.getOnReceiveOrNull(), new CombineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$2(combineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1, null, i10, anonymousClass23, i3, boolArr, receiveChannelArr, objArr));
                        }
                        i9 = i10 + 1;
                        selectBuilderImpl2 = selectBuilderImpl;
                        receiveChannelArr = receiveChannelArr2;
                        anonymousClass24 = anonymousClass22;
                        anonymousClass2 = anonymousClass23;
                        coroutineScope = coroutineScope2;
                        i = i3;
                    }
                    selectBuilderImpl = selectBuilderImpl2;
                    anonymousClass22 = anonymousClass24;
                    anonymousClass23 = anonymousClass2;
                    coroutineScope2 = coroutineScope;
                    i3 = i;
                    receiveChannelArr2 = receiveChannelArr;
                    result = selectBuilderImpl.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(anonymousClass22);
                    }
                    if (result == obj2) {
                        return obj2;
                    }
                    receiveChannelArr = receiveChannelArr2;
                    anonymousClass2 = anonymousClass23;
                    coroutineScope = coroutineScope2;
                    i = i3;
                    i5 = 1;
                    length = boolArr.length;
                    i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                        }
                        i2++;
                    }
                    if (!z) {
                        return Unit.INSTANCE;
                    }
                }
            }
        }
    }

    public static final <R, T> Object combineInternal(FlowCollector<? super R> flowCollector, Flow<? extends T>[] flowArr, Function0<T[]> function0, Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(flowCollector, flowArr, function0, function3, null), continuation);
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$onReceive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$onReceive$1", f = "Combine.kt", i = {0, 1}, l = {90, 90}, m = "invokeSuspend", n = {"it", "it"}, s = {"L$0", "L$0"})
    public static final class C01551 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0 $onClosed;
        final /* synthetic */ Function2 $onReceive;
        Object L$0;
        int label;
        private Object p$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01551(Function0 function0, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$onClosed = function0;
            this.$onReceive = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C01551 c01551 = new C01551(this.$onClosed, this.$onReceive, completion);
            c01551.p$0 = obj;
            return c01551;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((C01551) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x003e A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.p$0;
                if (obj2 == null) {
                    this.$onClosed.invoke();
                } else {
                    Function2 function2 = this.$onReceive;
                    this.L$0 = obj2;
                    this.label = 2;
                    this.L$0 = obj2;
                    this.label = 1;
                    obj = function2.invoke(obj2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (obj == coroutine_suspended) {
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            Object obj2 = this.p$0;
            if (obj2 == null) {
                this.$onClosed.invoke();
            } else {
                Function2 function2 = this.$onReceive;
                InlineMarker.mark(0);
                function2.invoke(obj2, this);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive(SelectBuilder<? super Unit> selectBuilder, boolean z, ReceiveChannel<? extends Object> receiveChannel, Function0<Unit> function0, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2) {
        if (z) {
            return;
        }
        selectBuilder.invoke(receiveChannel.getOnReceiveOrNull(), new C01551(function0, function2, null));
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$asFairChannel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$asFairChannel$1", f = "Combine.kt", i = {0, 0, 0}, l = {144}, m = "invokeSuspend", n = {"$this$produce", "channel", "$this$collect$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class C01531 extends SuspendLambda implements Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $flow;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        private ProducerScope p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01531(Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$flow = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C01531 c01531 = new C01531(this.$flow, completion);
            c01531.p$ = (ProducerScope) obj;
            return c01531;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Object> producerScope, Continuation<? super Unit> continuation) {
            return ((C01531) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = this.p$;
                SendChannel channel = producerScope.getChannel();
                if (channel == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelCoroutine<kotlin.Any>");
                }
                final ChannelCoroutine channelCoroutine = (ChannelCoroutine) channel;
                Flow flow = this.$flow;
                FlowCollector<Object> flowCollector = new FlowCollector<Object>() { // from class: kotlinx.coroutines.flow.internal.CombineKt$asFairChannel$1$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public Object emit(Object obj2, Continuation continuation) {
                        ChannelCoroutine channelCoroutine2 = channelCoroutine;
                        if (obj2 == null) {
                            obj2 = NullSurrogateKt.NULL;
                        }
                        return channelCoroutine2.sendFair(obj2, continuation);
                    }
                };
                this.L$0 = producerScope;
                this.L$1 = channelCoroutine;
                this.L$2 = flow;
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReceiveChannel<Object> asFairChannel(CoroutineScope coroutineScope, Flow<?> flow) {
        return ProduceKt.produce$default(coroutineScope, null, 0, new C01531(flow, null), 3, null);
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$asChannel$1, reason: invalid class name */
    /* JADX INFO: compiled from: Combine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$asChannel$1", f = "Combine.kt", i = {0, 0}, l = {144}, m = "invokeSuspend", n = {"$this$produce", "$this$collect$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $flow;
        Object L$0;
        Object L$1;
        int label;
        private ProducerScope p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$flow = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$flow, completion);
            anonymousClass1.p$ = (ProducerScope) obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Object> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = this.p$;
                Flow flow = this.$flow;
                FlowCollector<Object> flowCollector = new FlowCollector<Object>() { // from class: kotlinx.coroutines.flow.internal.CombineKt$asChannel$1$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public Object emit(Object obj2, Continuation continuation) {
                        SendChannel channel = producerScope.getChannel();
                        if (obj2 == null) {
                            obj2 = NullSurrogateKt.NULL;
                        }
                        return channel.send(obj2, continuation);
                    }
                };
                this.L$0 = producerScope;
                this.L$1 = flow;
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReceiveChannel<Object> asChannel(CoroutineScope coroutineScope, Flow<?> flow) {
        return ProduceKt.produce$default(coroutineScope, null, 0, new AnonymousClass1(flow, null), 3, null);
    }

    public static final <T1, T2, R> Flow<R> zipImpl(Flow<? extends T1> flow, Flow<? extends T2> flow2, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new CombineKt$zipImpl$$inlined$unsafeFlow$1(flow, flow2, transform);
    }
}
