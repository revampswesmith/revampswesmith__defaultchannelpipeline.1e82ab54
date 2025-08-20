public class DummyHandler implements ChannelHandler {
    public void handlerAdded(ChannelHandlerContext ctx) {
        // Noop
    }

    /**
     * Gets called after the {@link ChannelHandler} was removed from the actual context and it doesn't handle events
     * anymore.
     */
    public void handlerRemoved(ChannelHandlerContext ctx) {
        // noop
    }

    /**
     * Gets called if a {@link Throwable} was thrown.
     *
     * @deprecated if you want to handle this event you should implement {@link ChannelInboundHandler} and
     * implement the method there.
     */
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        // noop
    }
}