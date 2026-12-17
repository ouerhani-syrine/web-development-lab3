package tn.isimm.promptpulse.service;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import java.util.*;
@Service
public class AiAssistantService {
 private final ChatClient chatClient; private final ToolCallbackProvider tools; private final JdbcTemplate jdbc;
 public AiAssistantService(ChatClient.Builder builder, ToolCallbackProvider tools, JdbcTemplate jdbc){
  this.chatClient=builder.defaultSystem("You are PromptPulse, an assistant for AI token usage. Never invent database figures. For actual usage and quota questions, call getMonthlyUsage. If the tool is unavailable, say that you cannot verify the figures.").build();
  this.tools=tools; this.jdbc=jdbc;
 }
 public String ask(String question,String conversationId){
  String history=loadHistory(conversationId);
  String answer=chatClient.prompt().user("Conversation history:\n"+history+"\nCurrent question: "+question).toolCallbacks(tools).call().content();
  save(conversationId,"user",question); save(conversationId,"assistant",answer);
  return answer;
 }
 public Flux<String> stream(String question,String conversationId){
  String history=loadHistory(conversationId);
  StringBuilder collected=new StringBuilder();
  return chatClient.prompt().user("Conversation history:\n"+history+"\nCurrent question: "+question)
   .toolCallbacks(tools).stream().content()
   .doOnNext(collected::append)
   .doOnComplete(()->{save(conversationId,"user",question);save(conversationId,"assistant",collected.toString());});
 }
 private String loadHistory(String id){
  return String.join("\n",jdbc.query("select role, content from conversation_messages where conversation_id=? order by id",
   (rs,n)->rs.getString("role")+": "+rs.getString("content"),id));
 }
 private void save(String id,String role,String content){
  jdbc.update("insert into conversation_messages(conversation_id,role,content) values(?,?,?)",id,role,content==null?"":content);
 }
}
