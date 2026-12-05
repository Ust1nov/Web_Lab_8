package org.example;

import com.google.gwt.user.client.rpc.SerializationException;
import com.google.gwt.user.client.rpc.SerializationStreamReader;
import com.google.gwt.user.client.rpc.SerializationStreamWriter;
import com.google.gwt.user.client.rpc.impl.ReflectionHelper;

@SuppressWarnings("deprecation")
public class GreetingResponse_FieldSerializer implements com.google.gwt.user.client.rpc.impl.TypeHandler {
  private static native java.lang.String getGreeting(org.example.GreetingResponse instance) /*-{
    return instance.@org.example.GreetingResponse::greeting;
  }-*/;
  
  private static native void setGreeting(org.example.GreetingResponse instance, java.lang.String value) 
  /*-{
    instance.@org.example.GreetingResponse::greeting = value;
  }-*/;
  
  private static native java.lang.String getServerInfo(org.example.GreetingResponse instance) /*-{
    return instance.@org.example.GreetingResponse::serverInfo;
  }-*/;
  
  private static native void setServerInfo(org.example.GreetingResponse instance, java.lang.String value) 
  /*-{
    instance.@org.example.GreetingResponse::serverInfo = value;
  }-*/;
  
  private static native java.lang.String getUserAgent(org.example.GreetingResponse instance) /*-{
    return instance.@org.example.GreetingResponse::userAgent;
  }-*/;
  
  private static native void setUserAgent(org.example.GreetingResponse instance, java.lang.String value) 
  /*-{
    instance.@org.example.GreetingResponse::userAgent = value;
  }-*/;
  
  public static void deserialize(SerializationStreamReader streamReader, org.example.GreetingResponse instance) throws SerializationException {
    setGreeting(instance, streamReader.readString());
    setServerInfo(instance, streamReader.readString());
    setUserAgent(instance, streamReader.readString());
    
  }
  
  public static org.example.GreetingResponse instantiate(SerializationStreamReader streamReader) throws SerializationException {
    return new org.example.GreetingResponse();
  }
  
  public static void serialize(SerializationStreamWriter streamWriter, org.example.GreetingResponse instance) throws SerializationException {
    streamWriter.writeString(getGreeting(instance));
    streamWriter.writeString(getServerInfo(instance));
    streamWriter.writeString(getUserAgent(instance));
    
  }
  
  public Object create(SerializationStreamReader reader) throws SerializationException {
    return org.example.GreetingResponse_FieldSerializer.instantiate(reader);
  }
  
  public void deserial(SerializationStreamReader reader, Object object) throws SerializationException {
    org.example.GreetingResponse_FieldSerializer.deserialize(reader, (org.example.GreetingResponse)object);
  }
  
  public void serial(SerializationStreamWriter writer, Object object) throws SerializationException {
    org.example.GreetingResponse_FieldSerializer.serialize(writer, (org.example.GreetingResponse)object);
  }
  
}
