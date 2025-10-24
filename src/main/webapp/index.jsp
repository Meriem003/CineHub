<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CinéHub - API REST</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }
        .container {
            background: white;
            padding: 40px;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            max-width: 800px;
            width: 100%;
        }
        h1 {
            color: #667eea;
            margin-bottom: 10px;
            font-size: 2.5em;
        }
        .subtitle {
            color: #666;
            margin-bottom: 30px;
            font-size: 1.1em;
        }
        .endpoints {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin-top: 20px;
        }
        .endpoint-group {
            margin-bottom: 20px;
        }
        .endpoint-group h3 {
            color: #764ba2;
            margin-bottom: 10px;
            border-bottom: 2px solid #764ba2;
            padding-bottom: 5px;
        }
        .endpoint {
            background: white;
            padding: 10px;
            margin: 5px 0;
            border-radius: 5px;
            border-left: 3px solid #667eea;
            font-family: 'Courier New', monospace;
            font-size: 0.9em;
        }
        .method {
            display: inline-block;
            padding: 2px 8px;
            border-radius: 3px;
            font-weight: bold;
            margin-right: 10px;
            font-size: 0.8em;
        }
        .get { background: #28a745; color: white; }
        .post { background: #007bff; color: white; }
        .put { background: #ffc107; color: black; }
        .delete { background: #dc3545; color: white; }
        .status {
            background: #28a745;
            color: white;
            padding: 10px 20px;
            border-radius: 5px;
            text-align: center;
            margin-bottom: 20px;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>🎬 CinéHub</h1>
        <p class="subtitle">API REST pour la gestion de catalogue de films</p>
        
        <div class="status">
            ✅ API disponible et opérationnelle
        </div>

        <div class="endpoints">
            <div class="endpoint-group">
                <h3>📽️ Films</h3>
                <div class="endpoint">
                    <span class="method get">GET</span> /api/films
                </div>
                <div class="endpoint">
                    <span class="method get">GET</span> /api/films/{id}
                </div>
                <div class="endpoint">
                    <span class="method post">POST</span> /api/films
                </div>
                <div class="endpoint">
                    <span class="method put">PUT</span> /api/films/{id}
                </div>
                <div class="endpoint">
                    <span class="method delete">DELETE</span> /api/films/{id}
                </div>
            </div>

            <div class="endpoint-group">
                <h3>🎭 Réalisateurs</h3>
                <div class="endpoint">
                    <span class="method get">GET</span> /api/directors
                </div>
                <div class="endpoint">
                    <span class="method get">GET</span> /api/directors/{id}
                </div>
                <div class="endpoint">
                    <span class="method post">POST</span> /api/directors
                </div>
                <div class="endpoint">
                    <span class="method put">PUT</span> /api/directors/{id}
                </div>
                <div class="endpoint">
                    <span class="method delete">DELETE</span> /api/directors/{id}
                </div>
            </div>

            <div class="endpoint-group">
                <h3>🎬 Catégories</h3>
                <div class="endpoint">
                    <span class="method get">GET</span> /api/categories
                </div>
                <div class="endpoint">
                    <span class="method get">GET</span> /api/categories/{id}
                </div>
                <div class="endpoint">
                    <span class="method post">POST</span> /api/categories
                </div>
                <div class="endpoint">
                    <span class="method put">PUT</span> /api/categories/{id}
                </div>
                <div class="endpoint">
                    <span class="method delete">DELETE</span> /api/categories/{id}
                </div>
            </div>
        </div>

        <p style="margin-top: 20px; color: #666; text-align: center;">
            📚 Consultez le README pour la documentation complète de l'API
        </p>
    </div>
</body>
</html