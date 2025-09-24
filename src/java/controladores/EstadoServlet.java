package controladores;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.util.Arrays;
import java.util.List;
import modelo.Estado;
import modelo.Resposta;
import utils.Utils;

/**
 *
 * @author Prof. Dr. David Buzatto
 */
@WebServlet( name = "ServicosServlet", urlPatterns = { "/api/estados/*" } )
public class EstadoServlet extends HttpServlet {
    
    private Jsonb jsonb = JsonbBuilder.create();
    
    @Override
    protected void doGet( HttpServletRequest request, HttpServletResponse response )
        throws ServletException, IOException {
        
        response.setContentType( "application/json" );
        response.setCharacterEncoding( "UTF-8" );
        
        List<Estado> estados = Arrays.asList(
            new Estado( 1L, "São Paulo", "SP" ),
            new Estado( 2L, "Minas Gerais", "MG" )
        );
        
        String json = jsonb.toJson( estados );
        
        try ( PrintWriter out = response.getWriter() ) {
            response.setStatus( 201 );
            out.write( json );
        }
        
    }

    @Override
    protected void doPost( HttpServletRequest request, HttpServletResponse response )
        throws ServletException, IOException {
        
        response.setContentType( "application/json" );
        response.setCharacterEncoding( "UTF-8" );

        Estado estadoRecebido = jsonb.fromJson( 
            Utils.obterDados( request ),
            Estado.class
        );
        
        Estado estado = new Estado();
        estado.setId( 1L );
        estado.setNome( estadoRecebido.getNome() );
        estado.setSigla( estadoRecebido.getSigla() );
        
        try ( PrintWriter out = response.getWriter() ) {
            Resposta resposta = new Resposta( "Estado inserido com successo!", estado );
            response.setStatus( 201 );
            out.write( jsonb.toJson( resposta ) );
        }
        
    }
    
    @Override
    protected void doPut( HttpServletRequest request, HttpServletResponse response )
        throws ServletException, IOException {
        
        response.setContentType( "application/json" );
        response.setCharacterEncoding( "UTF-8" );
        
        Estado estadoRecebido = jsonb.fromJson( 
            Utils.obterDados( request ),
            Estado.class
        );
        
        String s = request.getPathInfo();
        Long id = Long.valueOf( s.substring( 1 ) );
        
        Estado estado = new Estado();
        estado.setId( id );
        estado.setNome( estadoRecebido.getNome() );
        estado.setSigla( estadoRecebido.getSigla() );
        
        try ( PrintWriter out = response.getWriter() ) {
            Resposta resposta = new Resposta( "Estado atualizado com successo!", estado );
            response.setStatus( 201 );
            out.write( jsonb.toJson( resposta ) );
        }
        
    }
    
    @Override
    protected void doDelete( HttpServletRequest request, HttpServletResponse response )
        throws ServletException, IOException {
        
        response.setContentType( "application/json" );
        response.setCharacterEncoding( "UTF-8" );
        
        String s = request.getPathInfo();
        Long id = Long.valueOf( s.substring( 1 ) );
        
        Estado estado = new Estado();
        estado.setId( id );
        
        try ( PrintWriter out = response.getWriter() ) {
            Resposta resposta = new Resposta( "Estado excluído com successo!", estado );
            response.setStatus( 201 );
            out.write( jsonb.toJson( resposta ) );
        }
        
    }

    @Override
    public String getServletInfo() {
        return "Servlet de Serviços de Teste para Estados";
    }

}
