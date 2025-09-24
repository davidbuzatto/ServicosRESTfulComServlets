let btnGet;
let btnPost;
let btnPut;
let btnDelete;

function iniciar() {
    
    btnGet = document.getElementById( "btnGet" );
    btnPost = document.getElementById( "btnPost" );
    btnPut = document.getElementById( "btnPut" );
    btnDelete = document.getElementById( "btnDelete" );
    
    btnGet.onclick = event => {
        
        let headers = {
            "Accept": "application/json",
            "Content-Type": "application/json"
        };

        fetch( "/ExemploServicos/api/estados", {
            method: "GET",
            headers: headers
        }).then( response => {
            if ( response.ok ) {
                return response.json();
            }
        }).then( dados => {
            console.log( dados );
        });
        
    };
    
    btnPost.onclick = event => {
        
        let dados = {
            nome: "São Paulo",
            sigla: "SP"
        };
        
        let headers = {
            "Accept": "application/json",
            "Content-Type": "application/json"
        };

        fetch( "/ExemploServicos/api/estados", {
            method: "POST",
            headers: headers,
            body: JSON.stringify( dados )
        }).then( response => {
            if ( response.ok ) {
                return response.json();
            }
        }).then( dados => {
            console.log( dados );
        });
        
    };
    
    btnPut.onclick = event => {
        
        let id = 2;
        
        let dados = {
            nome: "São Paulo",
            sigla: "SP"
        };
        
        let headers = {
            "Accept": "application/json",
            "Content-Type": "application/json"
        };

        fetch( `/ExemploServicos/api/estados/${id}`, {
            method: "PUT",
            headers: headers,
            body: JSON.stringify( dados )
        }).then( response => {
            if ( response.ok ) {
                return response.json();
            }
        }).then( dados => {
            console.log( dados );
        });
        
    };
    
    btnDelete.onclick = event => {
        
        let id = 1;
        
        let headers = {
            "Accept": "application/json",
            "Content-Type": "application/json"
        };

        fetch( `/ExemploServicos/api/estados/${id}`, {
            method: "DELETE",
            headers: headers
        }).then( response => {
            if ( response.ok ) {
                return response.json();
            }
        }).then( dados => {
            console.log( dados );
        });
        
    };
    
}

iniciar();