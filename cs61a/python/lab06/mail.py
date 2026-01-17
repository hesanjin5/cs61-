class Email:
    """An email has the following instance attributes:

        msg (str): the contents of the message
        sender (Client): the client that sent the email
        recipient_name (str): the name of the recipient (another client)
    """
    def __init__(self, msg, sender, recipient_name):
        self.msg = msg
        self.sender = sender
        self.recipient_name = recipient_name

class Server:
    """Each Server has one instance attribute called clients that is a
    dictionary from client names to client objects.
    """
    def __init__(self):
        self.clients = {}

    def send(self, email):
        """将邮件添加到目标客户端的收件箱里。"""
        self.clients[email.recipient_name].inbox.append(email)

    def register_client(self, client):
        """将客户端注册到服务器的客户端列表中。"""
        self.clients[client.name] = client

class Client:
    """客户端包含服务器、名称 (字符串) 和收件箱 (列表) 这些属性。

    >>> s = Server()
    >>> a = Client(s, 'Alice')
    >>> b = Client(s, 'Bob')
    >>> a.compose('Hello, World!', 'Bob')
    >>> b.inbox[0].msg
    'Hello, World!'
    >>> a.compose('CS 61A Rocks!', 'Bob')
    >>> len(b.inbox)
    2
    >>> b.inbox[1].msg
    'CS 61A Rocks!'
    >>> b.inbox[1].sender.name
    'Alice'
    """
    def __init__(self, server, name):
        self.inbox = []
        self.server = server
        self.name = name
        server.register_client(self,self.name)

    def compose(self, message, recipient_name):
        """向指定收件人发送邮件，内容为给定消息。"""
        email = Email(message, self, recipient_name)
        self.server.send(email)